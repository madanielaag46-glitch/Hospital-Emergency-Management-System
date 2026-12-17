# Test Results

Run: java HospitalTest
Result: 10 PASSED, 0 FAILED

1. Valid Registration - PASS
2. Invalid Age - PASS
3. Blank Name - PASS
4. Duplicate Patient - PASS
5. Priority Sorting - PASS (Critical first)
6. No Double Room - PASS
7. Room Full Exception - PASS
8. Concurrency 5 threads / 3 rooms - PASS (only 3 succeed)
9. Diagnostic Interrupt - PASS
10. Report Generation - PASS

Concurrency Test: 5 simultaneous RoomAllocationWorkers, only 3 got rooms, 2 got RoomUnavailableException. No deadlock, no double-assign.

GUI Manual Test: Register -> Triage -> Assign Room -> Diagnostic -> Report -> Discharge - ALL WORKING
Screenshot: [Paste your GUI screenshot here]
