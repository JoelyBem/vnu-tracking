UNV TRACKING
=======

INSTALLATION
-------------

Clone the repository from Github:
~~~shell
git clone https://github.com/JoelyBem/vnu-tracking.git
~~~

Add a couple of lines to your `~/.bashrc`:

```shell
export DOCKER_UID=$(id -u)
export DOCKER_GID=$(id -g)
```

Start the project
~~~shell
make init
~~~
Check that all docker service run with command `docker compose ps`, should contain three service:
- backend
- postgres
- frontend


CODE ARCHITECTURE
---------------

Services are split between folders:
- backend: for the API which based on spring boot
- frontend: base on vue 3

**Backend:**
On backend we use maven version 3.9.9 available on dockerhub. We use different dependency:
- maven for dependencies management
- flyway for db migrations: [Getting started with flyway](https://documentation.red-gate.com/fd/getting-started-with-flyway-184127223.html)
- spring boot as base framework
- postgresql as database
- spring-shell-starter: [Getting started](https://docs.spring.io/spring-shell/reference/getting-started.html) for some usefull commands
All API should be available under `/api` endpoints on ports 80.
To create an administrator after all service are running, you can use the command `make add-administrator`.

To run tests run the command `make mvn-test`

**Frontend:**
On frontend, there are only two main dependencies:
- vue js which is the base framework
- tailwind: use full for css and styles
Frontend is available under `/` on port 3000.

OTHER USEFULLY COMMANDS:
--------------
- compile backend: `make mvn-compile` (no need to re-run backend docker service)
- other command related to backend: `docker compose run --rm cli mvn_command` when mvn_command is other command like mvn install or mvn compile
- add package to frontend: `docker compose run --rm node-cli yarn add package_name`

FURTHER DOCUMENTATION:
--------------
For further docs:
- docker: [Docker engine](https://docs.docker.com/engine/)
- docker compose: [Docker compose](https://docs.docker.com/compose/)
- vue 3: [Guide](https://vuejs.org/guide/introduction.html)
- postgresql: [PostgreSQL 16.9 Documentation](https://www.postgresql.org/docs/16/index.html)
- frontend mockup: [UIZARD](https://app.uizard.io/prototypes/WOMgX8EGVofyVgwmGRm4)