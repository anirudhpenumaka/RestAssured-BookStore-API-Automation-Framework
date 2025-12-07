
---

#  **BookStore-TestCases.md**

```markdown
#  BookStore API – Test Cases  
End-to-end test cases automated using RestAssured.

---

##  **1. Create User – Positive Test**
**Endpoint:** `POST /Account/v1/User`  
**Request:** username + password  
**Validations:**  
- Status code = **201**  
- Response contains correct `username`  
- Extract and store `userID`

---

##  **2. Generate Token – Positive Test**
**Endpoint:** `POST /Account/v1/GenerateToken`  
**Validations:**  
- Status code = **200**  
- Response `status` = `"Success"`  
- Extract and store `token`

---

##  **3. Get All Books – Positive Test**
**Endpoint:** `GET /BookStore/v1/Books`  
**Validations:**  
- Status code = **200**  
- Books array size > 0  
- Extract first ISBN for adding

---

##  **4. Add Book to User**
**Endpoint:** `POST /BookStore/v1/Books`  
**Headers:** Authorization Bearer Token  
**Validations:**  
- Status code = **201**  
- Response `books[0].isbn` = selected ISBN  
- Store added ISBN for next test

---

##  **5. Replace Book (PUT)**
**Endpoint:** `PUT /BookStore/v1/Books/{ISBN}`  
**Headers:** Authorization Bearer Token  
**Validations:**  
- Status code = **200**  
- Response contains updated ISBN  
- Ensure book was replaced successfully  

---

##  **6. Delete Book – Final Cleanup**
**Endpoint:** `DELETE /BookStore/v1/Book`  
**Validations:**  
- Status code = **204**  
- No response body expected  

---

#  Summary  
This test suite performs a full user journey:

✔ Create →  
✔ Login →  
✔ Get Books →  
✔ Add Book →  
✔ Replace Book →  
✔ Delete Book  

Ensuring complete coverage of the ToolsQA BookStore API.

