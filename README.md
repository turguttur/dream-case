# Backend Engineering Case Study

Add brief explanation of how you organized your implementation and the choices you made in terms of design while solving problems

How to use VS Code Dev containers with my docker compose?
* Combining docker compose dev containers for production like deployment in your development env.
* Keep using our base docker-compose.yml file that we use for deploying staging/prod in order to maintain an identical
deployment between dev and staging/prod.
* Override certain configs of the base docker-compose.yml - some base configs might be to build docker container from
a production image (which correct for deploying in prod), but when developing locally you want to build your image from
local Dockerfile which will be deploying your latest dev (non prod ready code)
* Connect to any of our deployed container and use it as a dev container so that we can do development and debugging inside it.

Configuring ONE Service to run as VS Code dev container during the docker compose up.

.devcontainer:
    name: "Dream Games Backend Engineering Case Study"
    dockerComposeFile: [
        "../docker-compose.yml"
    ]
    service: "app"
    shutdownAction: "stopCompose"
    workspaceFolder: "/workspace"

To use development container in VSCode, follow these steps:
* Install Dev Containers from VSCode extensions.
* Open a remote window (CMD + Shift + P) then rebuild and reopen in container.
* Then you can access inside the container, after that you could run spring boot project.
  
To use production/staging env:
* use docker compose build.
* use docker compose up command.

ENDPOINTS:
* POST /api/user { username: "username", county: "country" }
* GET /api/user
* GET /api/user?userId=1
* GET /api/user/rank?tournamentId=1&userId=1
* GET /api/user/reward?userId=1
* PUT /api/user/{userId} { coins: 1}
* POST /api/tournament/enter?userId=1 (Enter the tournament)
* GET /api/tournament/leaderboard/group?groupId=1
* GET /api/tournament/leaderboard/country?tournamentId=1

- Tournament is created daily 00:00 UTC
- Users can enter tournament from differen countries and wait other users up to 60 seconds, if the conditions are met.
- Rewards are automatically entered at every tournament ends.