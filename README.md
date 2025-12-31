# Minecraft Docker Test Servers

This repository contains scripts for running local Minecraft servers to test plugins using Docker.

It is recommended to have the following directory structure. While this isn't required, the scripts have a built-in safeguard against running in the `__template` directory, ensuring that the templates stay clean.

```
test-servers
├── __template # Clone repository into here
│   ├── Single
│   ├── Network
│   ├── README.md
│   └── ...
├── 1.21.4
│   └── Single # Copy from __template/Single
├── 1.21.11
│   └── Network # Copy from __template/Network
└── ...
```

## Single Server

The `Single` directory contains configuration for, by default, a standard Paper server.

## Network

The `Network` directory contains configuration for two Paper servers, a Velocity server, MySQL, and Redis.

These servers should work out of the box. No need configure the Paper servers as backends or set up player information forwarding, this is automatic. The Paper servers are configured as `backend1` and `backend2`.

MySQL is configured with a database called `mcdb`, the username, password, and root password match the database name. Port 3306 is exposed to allow connection with an external MySQL client.

To connect to MySQL, use the hostname `mysql`. To connect to Redis, use the hostname `redis`.

To add shared plugins (or plugin config), you can place these in `data/shared/plugins`. The contents of this directory will be copied over to both backend servers on startup.