# E‑cart (Spring Boot + React)

A minimal end‑to‑end demo where you can view products, add to bag, and checkout. Includes Dockerfiles and Kubernetes manifests.

## Directory
```
ecart-monorepo/
  backend/   # Spring Boot API
  frontend/  # React (Vite)
  k8s/       # Kubernetes manifests
```
## Backend (local)
```bash
cd backend
./mvnw spring-boot:run   # if wrapper added; otherwise: mvn spring-boot:run
```
Endpoints:
- `GET /api/products`
- `POST /api/cart/ensure` → `{cartId}`
- `GET /api/cart/{cartId}`
- `POST /api/cart/{cartId}/add` body: `{productId, quantity}`
- `POST /api/cart/{cartId}/update` body: `{productId, quantity}`
- `GET /api/cart/{cartId}/total`
- `POST /api/checkout/{cartId}`

## Frontend (local)
```bash
cd frontend
npm install
npm run dev
```
The dev server proxies `/api` to `http://localhost:8080` (see `vite.config.js`).

## Docker (local)
Build images:
```bash
# Backend
cd backend
docker build -t ecart-backend:latest .
# Frontend
cd ../frontend
docker build -t ecart-frontend:latest .
```
Run with Docker:
```bash
docker network create ecart-net || true
docker run -d --name ecart-backend --network ecart-net -p 8080:8080 ecart-backend:latest
docker run -d --name ecart-frontend --network ecart-net -p 5173:80 ecart-frontend:latest
```
Open http://localhost:5173

## Kubernetes
Prereqs: an NGINX ingress controller and DNS/hosts entry for `ecart.local` pointing to your ingress.
Apply:
```bash
kubectl apply -f k8s/manifests.yaml
```
Then browse: `http://ecart.local/` (frontend) and API at `http://ecart.local/api/...`

> Note: Manifests reference local images (`ecart-frontend:latest`, `ecart-backend:latest`). Push to a registry and update the image fields if your cluster nodes cannot access local Docker images. For Minikube you can `eval $(minikube docker-env)` and build images directly into the cluster.

## Notes
- Backend is in‑memory for simplicity. Replace `StoreService` with a persistence layer as needed.
- Images live under `frontend/public/images` and are referenced by `/images/...` URLs.
```

