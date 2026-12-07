# TODO 12 · Test Log and Reflection

Name: Angeles, Czarevna Alexandria F.    Section: COM 242    Date: 12/07/26

Device or emulator used (name and API level): Android 16.0 ("Baklava") API 36    Does it have a map app? (yes / no / tested both): Yes

## Self-check result

LabSelfCheckTest: 8 / 8 passed. If any failed, write the test name and what you think caused it:

__________________________________________________________________________________

## Manual tests

| # | Test | Input or change | Expected result | Actual result | Pass? |
|---|---|---|---|---|---|
| 1 | Valid input | Campus Tech Expo, 40 | Details: Campus Tech Expo • Seats: 40 • National University Manila | Displayed exact title, Seats: 40, venue, and enabled map button | Pass |
| 2 | Zero seats | Campus Tech Expo, 0 | Seats: 0 | Displayed Seats: 0 | Pass |
| 3 | Blank title | (spaces), 40 | Error on title, stays on form | Error shown; remained on form | Pass |
| 4 | Blank seats | Campus Tech Expo, (blank) | Error on seats, stays on form | Error shown; remained on form | Pass |
| 5 | Too large | Campus Tech Expo, 2147483648 | Error on seats, stays on form | Error shown; no crash | Pass |
| 6 | Missing data | SEATS and VENUE putExtra lines commented out | Seats unavailable • Venue unavailable • map button disabled | Displayed both fallbacks and disabled openMap | Pass |
| 7 | Map handoff | Tap Open venue in Maps | Map app opens, or "No map app available." and screen stays open | Map app opened / No map app available Toast shown | Pass |

Screenshots attached (file names): _____________________________________

## Reflection (3–5 sentences)

Explain:
1. Why does opening Event Details use an explicit Intent?
   We use an explicit intent to navigate directly to our own Event Details screen (`EventDetailsActivity`) and securely pass the event info like title and seats using `putExtra()`.
2. Why does opening the venue use an implicit Intent?
   We use an implicit intent for the map because we want to hand off the venue address to any available map app on the device (like Google Maps) instead of having to build our own map viewer.
3. How does the receiver tell 0 seats apart from missing seat data?
   The receiver checks `hasExtra("SEATS")` first. Because `getIntExtra()` returns a fallback number even when no extra is sent, checking `hasExtra()` lets us know whether the user actually entered 0 seats or if the seat data was missing.
