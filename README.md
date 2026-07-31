**Confidentiality Notice**

This repository is the exclusive property of HAEID and is provided solely for candidate evaluation purposes.
Access is limited to selected candidates only.
Any copying, distribution, disclosure, or use of this material outside the scope of this assessment is strictly prohibited.
All contents remain the intellectual property of HAEID.

# Live Coding Test — In‑Memory Cache (Java)

**⏱ Duration:** 30–45 minutes  
**💻 Language:** Java  
**🧪 Format:** Live coding with unit tests  
**📦 Deliverable:** Implement the `CacheImpl` class so all tests pass

---

## Overview

You are asked to implement an **in‑memory cache** with:

- **FIFO (First-In First-Out) Eviction**
  - FIFO (First-In First-Out) eviction is a cache eviction strategy that removes the oldest entry when the cache reaches its capacity limit.
  - When the cache is full and a new entry is added, the entry that was inserted earliest is evicted.
  - Accessing an entry through get() does not affect eviction order.
- **TTL (Time‑To‑Live) expiration**
  - TTL (Time‑To‑Live) expiration is a cache mechanism that automatically invalidates and removes an entry after a fixed amount of time has passed since it was added (or last updated).
- **Thread‑safe access**
  - Thread‑safe access means the cache works correctly when multiple threads access it at the same time, without causing data corruption or inconsistent state.
- **Asynchronous cleanup** (stretch goal)
  - Asynchronous cleanup is a cache mechanism where expired entries are removed automatically in the background, without requiring any cache operation (get, put, or size) to trigger the cleanup.

The challenge is **progressive**:
1. Start with a correct **FIFO cache**
   - Correct FIFO eviction with fixed capacity
   - Oldest inserted entry is evicted when capacity is exceeded
   - `get()` does not change eviction order
2. Extend it to handle **TTL**
   - Supports entries with `TtlCacheEntry`
   - Expired entries are not returned by `get()` and not counted in `size()`
3. Ensure **thread safety**
   - Cache is safe under concurrent `get()` and `put()`
   - No race conditions or inconsistent state
   - Capacity and eviction rules still hold under concurrency
4. (Optional) Improve with **async expiration cleanup**
   - Expired entries are cleaned up by a background process
   - Cleanup does **not** rely on calling `get()`, `put()`, or `size()`
5. (Optional) LRU Eviction
   - Support LRU (Least Recently Used) eviction instead of FIFO
   - Least recently accessed entry is evicted when capacity is exceeded
   - `get()` updates access order
   - Candidate should be able to explain trade-offs between FIFO and LRU

Focus on **correctness and clarity first**, then extend if time allows.

## Rules & Constraints

- ✅ Use JDK 21 minimum or compatible
- ✅ Use standard JDK only
  - No external libraries or frameworks
- ✅ Unit tests are provided
  - Use them to verify correctness and expected behavior
- ✅ Push your code to the provided Git repository/server
- ✅ You may consult/google from official JDK documentation only
  - JDK Javadoc is allowed

### ❌ Not allowed

- Using AI tools or code‑generation assistants
- Copying solutions from external sources
- Using third‑party libraries
- Modifying the provided interfaces or unit tests

## What We Evaluate

- Correct FIFO behavior
- Proper TTL handling
- Thread safety
- Code clarity and reasoning
- Ability to explain design decisions


## Expected Outcome
By the end of the session, you should have a working, thread‑safe FIFO cache with TTL support.
Async cleanup and LRU eviction is a bonus, not required.

Good luck!
