
set -euo pipefail


PROJECT_ID=$(gcloud config get-value project)
REGION="${REGION:-europe-west1}"
SERVICE_NAME="office-system"
IMAGE="gcr.io/${PROJECT_ID}/${SERVICE_NAME}"

echo "▶ Project : $PROJECT_ID"
echo "▶ Region  : $REGION"
echo "▶ Image   : $IMAGE"


echo ""
echo "=== Building Docker image ==="
docker build -t "$IMAGE" .

echo "=== Pushing to Google Container Registry ==="
docker push "$IMAGE"


echo ""
echo "=== Deploying to Cloud Run ==="
gcloud run deploy "$SERVICE_NAME" \
  --image "$IMAGE" \
  --region "$REGION" \
  --platform managed \
  --allow-unauthenticated \
  --port 8080 \
  --memory 512Mi \
  --cpu 1 \
  --min-instances 0 \
  --max-instances 3 \
  --set-secrets="DB_PASSWORD=DB_PASSWORD:latest,JWT_SECRET=JWT_SECRET:latest,DB_URL=DB_URL:latest,DB_USER=DB_USER:latest" \
  --set-env-vars="PORT=8080,JWT_EXPIRATION_MS=86400000"


echo ""
SERVICE_URL=$(gcloud run services describe "$SERVICE_NAME" \
  --region "$REGION" \
  --format "value(status.url)")

echo "✅ Deployed! Service URL: $SERVICE_URL"
echo "   Swagger UI : $SERVICE_URL/swagger-ui.html"
echo "   Health     : $SERVICE_URL/actuator/health"
