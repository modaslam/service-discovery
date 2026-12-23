# Security policy

## Report a vulnerability

Use [private vulnerability reporting](https://github.com/modaslam/service-discovery/security/advisories/new) and leave the details out of public issues. Say which commit you looked at, how to reproduce the problem and what an attacker could do with it.

Fixes go to the default branch. Older commits are not maintained.

## Before you put this on a network

This is a demo. The Eureka registry has no password, so anyone who can reach it can register a fake service and receive traffic meant for the real one. The gateway does not check who is calling. The Compose file only opens ports on your own machine for that reason. Secure the registry and add authentication and TLS before you expose it.
