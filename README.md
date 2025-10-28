# Support Request Bot System  
*A Java-based customer support bot for a computer shop using Behavioral Design Patterns.*

---

## System Overview
The **Support Request Bot System** simulates an automated support assistant for a computer shop.  
Customers can choose their type of support request — like hardware issues, software concerns, billing questions, or technical inquiries — and the system automatically routes and responds to them.

It demonstrates **three Behavioral Design Patterns working together**:
1. **Chain of Responsibility** – Processes each support request through a sequence of handlers:
   - `SpamFilterHandler` – filters spam or irrelevant requests  
   - `PriorityHandler` – classifies urgency  
   - `TriageHandler` – determines issue type  
   - `AssignmentHandler` – assigns request to appropriate support team  
   - `SupportHandler` – provides a suitable response  
   
2. **Strategy Pattern** – Chooses the correct support strategy dynamically based on the issue type (e.g., `HardwareSupportStrategy`, `SoftwareSupportStrategy`, `BillingSupportStrategy`).

3. **Observer Pattern** – Notifies support team observers (like agents or technicians) whenever a new valid request arrives, simulating a notification system.

---

## Prerequisites
Make sure you have the following before running the system:

- **Java Development Kit (JDK 17 or above)**  
- **VS Code** or any Java-supported IDE (IntelliJ IDEA, Eclipse, etc.)
- (Optional) A terminal to compile and run via command line

---

## How to Run
### Option 1 — Using VS Code
1. Open the project folder in VS Code.  
2. Ensure all `.java` files are under `src/com/supportsystem/...` package structure.  
3. Run the `Main.java` file (right-click → **Run Java**).  

### Option 2 — Using Command Line
```bash
cd src
javac com/supportsystem/**/*.java
java com.supportsystem.Main
