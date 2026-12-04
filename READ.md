# Getting started

## How to start
First thing you need to do is run the docker containers.

This means:
 3307 = Port on your Windows machine.
 3306 = Port inside the Docker MySQL container.

run the following command in the root directory of the project:
...
docker compose -v up -d
...

to stop the docker containers do
...
docker compose down
...

You might have delete the pre-existing volumes if you are encountering any issues with DB.