# Student Records Manager - User Test Cases

## Test Case 1 - Add Student

**Precondition:**  
The Student Records Manager is running.

**Steps:**
1. Select option `1 - Add student`.
2. Enter ID: `1`
3. Enter name: `Ada Lovelace`
4. Enter email: `ada@example.com`

**Expected Result:**  
The program displays `Student added.`

**Actual Result:**  
Pass

---

## Test Case 2 - List Students

**Precondition:**  
At least one student has been added.

**Steps:**
1. Select option `2 - List students`.

**Expected Result:**  
The stored student records are displayed.

**Actual Result:**  
Pass

---

## Test Case 3 - Find Student by ID

**Precondition:**  
Student ID `1` exists.

**Steps:**
1. Select option `3 - Find student`.
2. Enter ID: `1`

**Expected Result:**  
The matching student is displayed.

**Actual Result:**  
Pass

---

## Test Case 4 - Update Student

**Precondition:**  
Student ID `1` exists.

**Steps:**
1. Select option `4 - Update student`.
2. Enter ID: `1`
3. Enter a new name.
4. Enter a new email address.

**Expected Result:**  
The program displays `Student updated.` and the new details are stored.

**Actual Result:**  
Pass

---

## Test Case 5 - Delete Student

**Precondition:**  
Student ID `1` exists.

**Steps:**
1. Select option `5 - Delete student`.
2. Enter ID: `1`

**Expected Result:**  
The program displays `Student deleted.` and the student no longer appears in the list.

**Actual Result:**  
Pass

---

## Test Case 6 - Invalid Email

**Steps:**
1. Select option `1 - Add student`.
2. Enter a valid positive ID.
3. Enter a name.
4. Enter an invalid email such as `invalid-email`.

**Expected Result:**  
The application rejects the student and displays an error message.

**Actual Result:**  
Pass

---

## Test Case 7 - Student Not Found

**Steps:**
1. Select option `3 - Find student`.
2. Enter an ID that does not exist, such as `999`.

**Expected Result:**  
The application displays an error indicating that the student could not be found.

**Actual Result:**  
Pass

---

## Test Case 8 - Search Extension

**Precondition:**  
At least one student exists.

**Steps:**
1. Select option `7 - Search students`.
2. Enter part of a student's name or email.

**Expected Result:**  
All matching student records are displayed.

**Actual Result:**  
Pass