from fastapi import FastAPI
from fastapi import Body
import requests

app = FastAPI()
app = FastAPI(
    title="Digital Library API Gateway",
    version="1.0"
)

SPRING_URL = "http://localhost:8080"

@app.get("/")
def home():
    return {"message": "FastAPI Gateway Running"}

@app.get("/books")
def get_books():
    response = requests.get(f"{SPRING_URL}/books")
    return response.json()

@app.get("/users")
def get_users():
    response = requests.get(f"{SPRING_URL}/users")
    return response.json()

@app.get("/borrow")
def get_borrow_records():
    response = requests.get(f"{SPRING_URL}/borrow")
    return response.json()

@app.post("/borrow")
def borrow_book(data: dict = Body(...)):
    response = requests.post(
        f"{SPRING_URL}/borrow",
        json=data
    )
    return response.json()

@app.get("/books/{id}")
def get_book(id: int):
    response = requests.get(
        f"{SPRING_URL}/books/{id}"
    )

    print("Status:", response.status_code)
    print("Text:", response.text)

    try:
        return response.json()
    except:
        return {
            "status": response.status_code,
            "response": response.text
        }