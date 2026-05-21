from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from controllers.init import* # it is used to import all the routers defined in the controllers folder. The routers are defined in the authenticationController.py file and it is used to define the endpoints for signup and signin. The router is included in the main.py file using the include_router() method of FastAPI class. The prefix
app = FastAPI()
origin = ["http://localhost:5173"]

app.add_middleware( #middleware connects the fastapi and react
    CORSMiddleware,
    allow_origins=origin,
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)
app.include_router(AuthenticationRouter) #this is used to include the router defined in authenticationController.py file. The router is defined in authenticationController.py file and it is used to define the endpoints for signup and signin. The router is included in the main.py file using the include_router() method of FastAPI class. The prefix for the router is defined in the authenticationController.py file as /authservice. So all the endpoints defined in the authenticationController.py file will start with /authservice. For example, the endpoint for signup will be /authservice/signup and the endpoint for signin will be /authservice/signin.
@app.get("/")
def home():
    return "Started FastAPI on 15.4.2026...."
@app.get("/klu")#this is the endpoint for a perticular url the previus one ends and the new function begins as / ends and klu begins
def klu1():
    return "Welcome to KLU"