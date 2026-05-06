const BASE_URL = "http://localhost:8081";

// USERS
async function getUsers() {
  const res = await fetch(`${BASE_URL}/users`);
  return res.json();
}

// FLIGHTS
async function getFlights() {
  const res = await fetch(`${BASE_URL}/flights`);
  return res.json();
}

// BOOKINGS
async function getBookings(userId) {
  const res = await fetch(`${BASE_URL}/bookings/${userId}`);
  return res.json();
}

async function createBooking(data) {
  const res = await fetch(`${BASE_URL}/bookings`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(data)
  });
  return res.json();
}