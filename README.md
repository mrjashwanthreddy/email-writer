![Email Writer — Spring AI   /   React   /   Gmail](docs/banner.svg)

<p align="center">
  <a href="#how-it-works">How it works</a> &nbsp; · &nbsp; <a href="#run-locally"><strong>Run locally</strong></a> &nbsp; · &nbsp; <a href="#try-it">Try it</a> &nbsp; · &nbsp; <a href="https://github.com/mrjashwanthreddy">Developer profile ↗</a>
</p>

Turn a message into an editable reply in **Gmail**, a standalone **React app** or a direct API call. The Gmail extension inserts a draft into the editor and leaves the final review and send action to you.

## How it works

The [Gmail content script](email-writer-extention/content.js) extracts the message and requests a professional tone. The [controller](src/main/java/com/email/writer/controller/EmailWriterController.java) accepts the same request from the [React client](email-writer-frontend). The [prompt builder](src/main/java/com/email/writer/service/EmailGeneratorService.java) asks for a reply without a subject line.

```mermaid
flowchart LR
  A["Gmail or React"] -->|POST| B["Spring Boot"]
  B --> C["Spring AI"]
  C <-->|Prompt and response| D["Gemini"]
  B -->|Text| E["Editable draft"]
```

## Run locally

Use **JDK 21** and a Gemini API key. Set `GEMINI_KEY` privately in the backend process environment. Keep it out of source files, browser code and screenshots. From the repository root, run the Maven wrapper in PowerShell.

```powershell
if (-not $env:GEMINI_KEY) { throw "Set GEMINI_KEY in this session first." }
.\mvnw.cmd spring-boot:run
```

On macOS or Linux use `sh mvnw spring-boot:run` after setting the same variable. The extension expects **localhost:8080**. Stop other services using that port before starting this one.

> [!NOTE]
> Email text is sent to Gemini through the backend. Use synthetic examples and check provider usage limits. Review recipients, dates and commitments before sending a draft.

## Try it

Test `POST /api/email/generate` in a second PowerShell window before installing the extension.

```powershell
$body = @{
    emailContent = "Can we move our demo from Tuesday to Thursday at 2 PM?"
    tone = "friendly"
} | ConvertTo-Json

Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/email/generate" -ContentType "application/json" -Body $body
```

Expect a plain-text reply. Change `tone` to `formal` and compare the wording. The [request model](src/main/java/com/email/writer/dto/EmailRequest.java) also accepts an omitted tone.

### Chrome extension

1. Open `chrome://extensions` and enable **Developer mode**.
2. Choose **Load unpacked** and select [`email-writer-extention`](email-writer-extention) from your clone. The spelling matches the repository.
3. Reload Gmail, open a test thread, start a reply and choose **AI Reply**. Review the inserted draft.

### Standalone web app

With Node.js 22.12+ and npm installed, run the following in a separate terminal from the repository root. Open the URL printed by Vite.

```powershell
Set-Location email-writer-frontend
npm install
npm run dev
```

**If the API works but the extension does not**, check [the manifest](email-writer-extention/manifest.json), reload the extension and refresh the page. Gmail layout changes can affect how the extension finds the editor. If the API itself fails, check the backend environment, model access and quota.

---

**[Jashwanth Reddy Karumudi](https://github.com/mrjashwanthreddy)** &nbsp; · &nbsp; [LinkedIn](https://www.linkedin.com/in/jashwanth-java-developer/) &nbsp; · &nbsp; Next project → [F1 Race Engineer](https://github.com/mrjashwanthreddy/f1-telemetry-app)
