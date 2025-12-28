# smart-parking-system

## Overview
The current solution is designed to be flexible and extensible. It supports adding new vehicle types, parking slot types, and fee calculation strategies with minimal changes to the existing codebase.
Time is tracked in seconds for simplicity.

## Build and Run
The application can be started by running the `ParkingApplication` class.

## Example API Calls
A [Postman collection](./docs/parking.postman_collection.json) demonstrates the available API endpoints.

## Known Limitations / TODOs
- Duplicates processing should be handled.
- Administrative endpoints should be restricted and not exposed for public use.
- Additional validation and error handling can be improved.