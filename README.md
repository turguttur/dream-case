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


Rebuild and reopen in container
While i'm running that config, i'll get "Workspace does not exist error"

Because workspace folder doesnt exist in our dev container. Because our dev container is built from a production image which doesn't store our workspace code in a folder called /workspace/

To overcome, override existing production only docker compose configs when in development mode. We are not mounting/binding anything to the /workspace/ folder defined in devcontainer.json file.

staging/prod is that we are using production-ready built images for our deployment.

For dev I want:
* build our containers from their Dockerfile
* run our local source code inside the dev container by mounting it to the /workspace folder.
* ability to pass dev-only env variables.

I need 2 things:
* add another docker compose file that will override some of our base docker compose configs.
* update devcontiner.json to use 2 docker compose files.
  
./devcontainer/docker-compose.dev.yml
I need to only override app service

https://toptechtips.github.io/2023-05-17-docker-compose-multiple-dev-containers/

---------------
Next step: 
What is the architecture?
Connection to mysql?
User Controller?

redhat.fabric8-analytics

get maven from builder
turned base image jre to default to use maven

---------------

Project Structure:

controller
 |_ User Controller
 |_ 

models
 |_ UserModel

repository
 |_ UserRepository

Dto
 |_ CreateUserRequestDto

Service
 |_ UserService


for mapper, if i wont implement user mapper interface, i'll get:
Cannot find implementation for com.dreamgames.backendengineeringcasestudy.mapper.UserMapper

Test? - keep that in mind for later.

For the tournament:
- cron job or scheduler for every midnight to create new tournament?
- 

Session based user id distinction not provided, so you should send uid as query param (i know not safe but i have to be quick)

Tournament Endpoints:
 - GET /tournament/{id}/group get all groups 
 - GET /tournament/{id}/group/{groupId} 


hardest part is the matchmaking algorithm.

round robin match making

- each incoming request added to queue for its respective country also the timestamp is recorded.
- process the requests only if there are enough distinct req per country (5)
- checkRequestTimeouts mehod periodically checks for request timeouts and removes timed out requests from queue.
- logic must ensure that only distinct request per country are processed, while others wait in the queue.

flow: 
- user must opt in to current tournament ( su an isterleri saglar gibi dusun asil amac matchmaking yapabilmek)
- istekler queue'da bekletilecek.
- 
