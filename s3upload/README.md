# Spring Boot S3 Image Upload

## Setup

1. Update `src/main/resources/application.properties` with your AWS credentials:
   ```
   aws.access-key=YOUR_ACCESS_KEY
   aws.secret-key=YOUR_SECRET_KEY
   aws.region=us-east-1
   aws.s3.bucket=your-bucket-name
   ```

2. Run the app:
   ```bash
   mvn spring-boot:run
   ```

## API Endpoints

### Upload a file
```
POST /api/files/upload
Content-Type: multipart/form-data
Body: file=<your image file>
```

**Response:**
```json
{
  "message": "File uploaded successfully!",
  "url": "https://your-bucket.s3.us-east-1.amazonaws.com/uuid_filename.jpg",
  "fileName": "photo.jpg",
  "size": 204800
}
```

### Delete a file
```
DELETE /api/files/delete/{fileName}
```

## Test with curl
```bash
curl -X POST http://localhost:8080/api/files/upload \
  -F "file=@/path/to/your/image.jpg"
```

## AWS S3 Bucket Policy (public read)
```json
{
  "Version": "2012-10-17",
  "Statement": [{
    "Effect": "Allow",
    "Principal": "*",
    "Action": "s3:GetObject",
    "Resource": "arn:aws:s3:::your-bucket-name/*"
  }]
}
```
