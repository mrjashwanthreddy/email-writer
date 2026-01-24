# Email Writer Assistant

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.8-green?style=flat-square&logo=spring)
![Spring AI](https://img.shields.io/badge/Spring%20AI-1.1.2-green?style=flat-square&logo=spring)
![React](https://img.shields.io/badge/React-19.2.0-blue?style=flat-square&logo=react)
![Vite](https://img.shields.io/badge/Vite-7.2.4-purple?style=flat-square&logo=vite)
![Chrome Extension](https://img.shields.io/badge/Chrome-Extension-yellow?style=flat-square&logo=googlechrome)

An AI-powered email reply generator that seamlessly integrates with Gmail through a Chrome extension, standalone web interface, and Spring Boot backend. This application leverages **Spring AI** with **Google Gemini** to generate professional, contextual email responses with customizable tones.

## 👤 Author

**Jashwanth Reddy**

- **GitHub**: [@mrjashwanthreddy](https://github.com/mrjashwanthreddy)
- **LinkedIn**: [@jashwanth-java-developer](https://www.linkedin.com/in/jashwanth-java-developer/)
- **Instagram**: [@mrjashwanthreddy](https://www.instagram.com/mr.jashwanthreddy/)

## 🚀 Features

- **AI-Powered Email Generation**: Utilizes Google Gemini 2.5 Flash model via Spring AI for intelligent email reply generation
- **Multi-Platform Access**:
  - **Chrome Extension**: Direct integration with Gmail for one-click AI replies
  - **Web Application**: Standalone React-based UI for email generation
  - **REST API**: Backend service for programmatic access
- **Customizable Tone**: Generate emails with different tones (Professional, Casual, Friendly)
- **Real-time Processing**: Fast response generation with streaming capabilities
- **Cross-Origin Support**: CORS-enabled backend for flexible frontend deployment
- **Modern UI**: Material-UI based responsive interface

## 📁 Project Structure

```
email-writer/
├── src/                          # Backend Spring Boot application
│   ├── main/
│   │   ├── java/com/email/writer/
│   │   │   ├── EmailWriterApplication.java
│   │   │   ├── controller/
│   │   │   │   └── EmailWriterController.java
│   │   │   ├── service/
│   │   │   │   └── EmailGeneratorService.java
│   │   │   └── dto/
│   │   │       └── EmailRequest.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── email-writer-frontend/        # React + Vite web application
│   ├── src/
│   │   ├── App.jsx
│   │   ├── App.css
│   │   ├── main.jsx
│   │   └── index.css
│   ├── package.json
│   └── vite.config.js
├── email-writer-extention/       # Chrome extension
│   ├── manifest.json
│   ├── content.js
│   └── content.css
└── pom.xml
```

## 🛠️ Prerequisites

### Backend

- **Java 21**
- **Maven 3.6+**
- **Google Gemini API Key** - [Get API Key](https://ai.google.dev/)

### Frontend

- **Node.js 18+**
- **npm or yarn**

### Chrome Extension

- **Google Chrome Browser**
- **Developer Mode enabled**

## ⚙️ Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/mrjashwanthreddy/email-writer.git
cd email-writer
```

### 2. Backend Setup

#### Configure API Key

Set your Google Gemini API key as an environment variable:

**Windows (PowerShell):**

```powershell
$env:GEMINI_KEY="your-api-key-here"
```

**Linux/Mac:**

```bash
export GEMINI_KEY="your-api-key-here"
```

Or update `src/main/resources/application.properties`:

```properties
spring.ai.google.genai.api-key=your-api-key-here
```

#### Build and Run Backend

```bash
# Using Maven Wrapper
./mvnw clean install
./mvnw spring-boot:run

# Or using Maven
mvn clean install
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 3. Frontend Setup

Navigate to the frontend directory and install dependencies:

```bash
cd email-writer-frontend
npm install
```

#### Run Development Server

```bash
npm run dev
```

The frontend will be available at `http://localhost:5173`

#### Build for Production

```bash
npm run build
npm run preview
```

### 4. Chrome Extension Setup

1. Open Chrome and navigate to `chrome://extensions/`
2. Enable **Developer mode** (toggle in top-right corner)
3. Click **Load unpacked**
4. Select the `email-writer-extention` folder from the project directory
5. The extension will be installed and ready to use

## 🎯 Usage

### Web Application

1. Open the web application at `http://localhost:5173`
2. Paste the original email content in the text area
3. (Optional) Select a tone from the dropdown:
   - Professional
   - Casual
   - Friendly
4. Click **Generate Reply**
5. Copy the generated response to your clipboard

### Chrome Extension (Gmail Integration)

1. Open Gmail in Chrome
2. Click on any email to read it
3. Click **Reply** or **Compose**
4. Look for the **AI Reply** button in the compose toolbar
5. Click the button to automatically generate and insert a reply based on the email content
6. Edit the generated reply as needed and send

### REST API

#### Endpoint

```
POST http://localhost:8080/api/email/generate
```

#### Request Body

```json
{
  "emailContent": "Thank you for your inquiry about our product...",
  "tone": "professional"
}
```

#### Response

```
Dear [Name],

Thank you for reaching out regarding our product...

Best regards,
[Your Name]
```

#### cURL Example

```bash
curl -X POST http://localhost:8080/api/email/generate \
  -H "Content-Type: application/json" \
  -d '{
    "emailContent": "Can we schedule a meeting next week?",
    "tone": "professional"
  }'
```

## 🏗️ Architecture

### Backend (Spring Boot + Spring AI)

**Key Components:**

- **EmailWriterController**: REST endpoint handling email generation requests
- **EmailGeneratorService**: Core service integrating with Spring AI ChatClient
- **EmailRequest DTO**: Data transfer object for request payload
- **Google Gemini Integration**: Configured via Spring AI with Gemini 2.5 Flash model

**Configuration:**

```properties
spring.ai.google.genai.api-key=${GEMINI_KEY}
spring.ai.google.genai.chat.options.model=gemini-2.5-flash
spring.ai.google.genai.chat.options.max-output-tokens=2000
```

### Frontend (React + Vite + Material-UI)

**Tech Stack:**

- **React 19.2.0**: UI library
- **Vite 7.2.4**: Build tool and dev server
- **Material-UI (MUI) 7.3.7**: Component library
- **Axios 1.13.2**: HTTP client

**Features:**

- Responsive design with Material-UI components
- Real-time loading states
- Error handling and user feedback
- Clipboard integration for easy copying

### Chrome Extension (Manifest V3)

**Components:**

- **manifest.json**: Extension configuration
- **content.js**: Content script for Gmail DOM manipulation
- **content.css**: Styling for injected UI elements

**Functionality:**

- Detects Gmail compose windows using MutationObserver
- Injects AI Reply button into Gmail toolbar
- Extracts email content from Gmail DOM
- Communicates with backend API
- Inserts generated reply into compose box

**Permissions:**

- `activeTab`: Access to current tab
- `storage`: Store user preferences
- Host permissions for `localhost:8080` and `mail.google.com`

## 🔧 Configuration

### Backend Configuration

Edit `src/main/resources/application.properties`:

```properties
# Application Name
spring.application.name=email-writer

# Google Gemini API Configuration
spring.ai.google.genai.api-key=${GEMINI_KEY}
spring.ai.google.genai.chat.options.model=gemini-2.5-flash
spring.ai.google.genai.chat.options.max-output-tokens=2000

# Server Configuration (optional)
# server.port=8080
```

### Frontend Configuration

Edit `email-writer-frontend/src/App.jsx` to change the API endpoint:

```javascript
const response = await axios.post("http://localhost:8080/api/email/generate", {
  emailContent,
  tone,
});
```

### Extension Configuration

Edit `email-writer-extention/content.js` to change the API endpoint:

```javascript
const response = await fetch("http://localhost:8080/api/email/generate", {
  method: "POST",
  headers: {
    "Content-Type": "application/json",
  },
  body: JSON.stringify({
    emailContent: emailContent,
    tone: "professional",
  }),
});
```

## 📝 API Documentation

### Generate Email Reply

**Endpoint:** `POST /api/email/generate`

**Request:**
| Field | Type | Required | Description |
|-------|------|----------|-------------|
| emailContent | String | Yes | The original email content to reply to |
| tone | String | No | Desired tone (professional, casual, friendly) |

**Response:** Plain text email reply

**Status Codes:**

- `200 OK`: Successfully generated reply
- `400 Bad Request`: Invalid request payload
- `500 Internal Server Error`: Server error or API failure

## 🧪 Testing

### Backend Testing

```bash
./mvnw test
```

### Frontend Testing

```bash
cd email-writer-frontend
npm run lint
```

### Manual Testing Checklist

**Backend:**

- [ ] API responds to POST requests
- [ ] Different tones generate appropriate responses
- [ ] Error handling for invalid API keys
- [ ] CORS headers are properly set

**Frontend:**

- [ ] UI loads without errors
- [ ] Form validation works
- [ ] Loading states display correctly
- [ ] Copy to clipboard functionality works

**Extension:**

- [ ] Button appears in Gmail compose window
- [ ] Email content is correctly extracted
- [ ] Generated reply is inserted properly
- [ ] Works with reply and new compose

## 🚀 Deployment

### Backend Deployment

**Build JAR:**

```bash
./mvnw clean package
java -jar target/email-writer-0.0.1-SNAPSHOT.jar
```

**Environment Variables:**

```bash
export GEMINI_KEY=your-api-key
export SERVER_PORT=8080
```

### Frontend Deployment

**Build:**

```bash
cd email-writer-frontend
npm run build
```

Deploy the `dist` folder to your hosting service (Vercel, Netlify, etc.)

### Extension Publishing

1. Create a ZIP of the `email-writer-extention` folder
2. Go to [Chrome Web Store Developer Dashboard](https://chrome.google.com/webstore/devconsole)
3. Upload the ZIP file
4. Fill in store listing details
5. Submit for review

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 🐛 Troubleshooting

### Backend Issues

**Problem:** API key not found

```
Solution: Ensure GEMINI_KEY environment variable is set correctly
```

**Problem:** Port 8080 already in use

```
Solution: Change port in application.properties or stop the conflicting service
```

### Frontend Issues

**Problem:** CORS errors

```
Solution: Ensure backend has @CrossOrigin annotation and is running
```

**Problem:** Cannot connect to backend

```
Solution: Verify backend is running on http://localhost:8080
```

### Extension Issues

**Problem:** Button not appearing in Gmail

```
Solution: Refresh Gmail page, check extension is enabled in chrome://extensions/
```

**Problem:** API request fails

```
Solution: Ensure backend is running and extension has localhost:8080 permission
```

## 🔮 Future Enhancements

- [ ] Support for multiple languages
- [ ] Email template library
- [ ] Conversation history tracking
- [ ] Advanced tone customization
- [ ] Integration with other email clients (Outlook, Yahoo)
- [ ] Offline mode with cached responses
- [ ] User authentication and personalization
- [ ] Analytics dashboard for usage tracking

## 📞 Support

For issues, questions, or suggestions:

- Open an issue on GitHub
- Contact: [@mrjashwanthreddy](https://github.com/mrjashwanthreddy)

---

**Made with ❤️ by Jashwanth Reddy**
