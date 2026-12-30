# Day-11: Circuit Breaker using Resilience4J

**Student:** Raghavendra  

## Exercises Completed
1. Integrated `resilience4j-spring-boot3:2.2.0` + `spring-boot-starter-aop` + `spring-boot-starter-actuator`.
2. Configured `courseServiceCB`:
   - `slidingWindowSize`: `4`
   - `minimumNumberOfCalls`: `2`
   - `failureRateThreshold`: `50%`
   - `waitDurationInOpenState`: `4s`
   - `permittedNumberOfCallsInHalfOpenState`: `2`
   - `automaticTransitionFromOpenToHalfOpenEnabled`: `true`
   - Fallback method: `courseFallback(...)`
3. Simulated Course Service failure (port `8082` offline).
4. Verified fallback JSON response.
5. Observed all 3 Circuit Breaker states live: **`CLOSED` → `OPEN` → `HALF_OPEN`**.

## Output Screenshots
- `screenshots/resilience4j-output.png` — Live state transitions (`CLOSED` → `OPEN` → `HALF_OPEN`) and fallback response.
