# AtlasProxy

**AtlasProxy** is a high-performance multithreaded HTTP proxy server implemented in C++ on Linux. It is designed to handle multiple concurrent client requests efficiently using a thread-per-request model with mutex-based synchronization.

The proxy server incorporates an O(1) LRU (Least Recently Used) cache to minimize latency for frequently accessed resources and implements a round-robin load balancer to distribute traffic evenly across backend servers.

## Features

- **High-Performance Architecture**: utilizes a thread-per-request model to handle multiple client connections concurrently.
- **LRU Caching**: Implements an O(1) cache using a combination of a hashmap and a doubly-linked list for fast retrieval and efficient memory management.
- **Load Balancing**: Distributes incoming requests across multiple backend servers using a Round-Robin algorithm.
- **Connection Optimization**: Supports connection reuse to reduce handshake overhead and improve response times.
- **Robust Error Handling**: Handles standard HTTP error codes including:
  - `400 Bad Request`
  - `403 Forbidden`
  - `404 Not Found`
  - `500 Internal Server Error`

## Future Improvements

- **Dynamic Cache Resizing**: Ability to adjust cache size at runtime based on memory constraints.
- **High Concurrency I/O**: Migration to an `epoll`-based event loop for handling thousands of concurrent connections more efficiently than the thread-per-request model.

## Technology Stack

- **Language**: C++
- **Platform**: Linux
- **Key Concepts**: Multithreading, Networking (Sockets), Synchronization (Mutexes), Data Structures (Hashmap, Doubly Linked List)

## Build and Run

To compile and run the project:

```bash
# Clone the repository
git clone https://github.com/ra9huvansh/atlas-proxy.git
cd atlas-proxy

# Compile (example using g++)
g++ -o atlas_proxy main.cpp -lpthread

# Run the proxy server
./atlas_proxy 8000
```
