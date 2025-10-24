### 🧩 1️⃣ Open Your Project

* Open **VS Code**.
* Click **File → Open Folder...**
* Select your **project folder** (the one containing your Java files).

---

### 📄 2️⃣ Create the README File

1. In the **Explorer sidebar** (left side of VS Code), right-click on your project folder.
2. Click **“New File”**.
3. Name it exactly:

   ```
   README.md
   ```

   > 🧠 “.md” means it’s a Markdown file (used for formatted documentation).

---

### ✍️ 3️⃣ Add Your Content

Paste this short version below inside your new `README.md` file 👇

```markdown
# 🎬 Modular Media Streaming Suite  

**Language:** Java  
**IDE:** Visual Studio Code  
**Topic:** Structural Design Patterns  

---

## 🏃‍♂️ How to Run the Project  

### Requirements  
- Java JDK 17 or higher  
- Visual Studio Code with Java Extension Pack  

### Steps to Run  
1. Open the project folder in VS Code.  
2. Make sure your files follow this structure:
```

src/com/example/media/

````
3. Open **MainDemo.java**.  
4. Run the program using:
```bash
cd src
javac com/example/media/**/*.java
java com.example.media.MainDemo
````

or click the **▶ Run** button in VS Code.

---

## 🧪 How to Test the Demo

### Demo Actions

1. Assemble a playlist (local + remote stream).
2. Play all media using the software renderer.
3. Switch renderer to hardware.
4. Add decorators (plugins) like watermark and subtitles.
5. Play a remote cached stream through the proxy.

### Expected Output

```
▶ Playing All Media:
Playing: Local Song from Local File: song.mp3
Playing: Live Stream from Cached HLS Stream: http://example.com/stream.m3u8
⚙ Switching to Hardware Renderer...
💧 Applying Watermark Plugin...
💬 Applying Subtitle Plugin...
```

---

## 📸 Example Command

```bash
java com.example.media.MainDemo
```

---


