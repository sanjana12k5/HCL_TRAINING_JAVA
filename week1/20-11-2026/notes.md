# 20 Nov 2026 - Threads and Concurrency

## Process vs Thread
| Process | Thread |
|---|---|
| Independent program in execution | Smallest unit of execution inside a process |
| Has its own memory space | Shares the process's heap memory |
| Heavy to create and switch | Light to create and switch |
| Communication needs IPC | Communication through shared objects |

## Creating threads
1. Extend `Thread` and override `run()`.
2. Implement `Runnable` (or pass a lambda) to `new Thread(...)`.
- Call `start()`, not `run()`. `run()` executes on the current thread.

## Thread lifecycle
NEW -> RUNNABLE -> RUNNING -> (BLOCKED / WAITING / TIMED_WAITING) -> TERMINATED

## Useful methods
- `sleep(ms)` pauses the current thread.
- `join()` waits for another thread to finish.
- `setPriority(1..10)`: MIN=1, NORM=5, MAX=10. Priority is only a hint to the scheduler.

## Concurrency vs Parallelism
- Concurrency: tasks make progress by interleaving.
- Parallelism: tasks run at the same instant on different cores.
