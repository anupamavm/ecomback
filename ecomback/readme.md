🧪 DEV MODE (LIVE RELOAD)

```
docker-compose -f docker-compose.yml -f docker-compose.dev.yml up --build
```

🔥 Behavior:
change code → auto reload
no rebuild needed


🚀 PROD MODE
```
docker-compose -f docker-compose.yml -f docker-compose.prod.yml up --build
```
🔥 Behavior:
optimized image
no source code inside container
rebuild required for changes