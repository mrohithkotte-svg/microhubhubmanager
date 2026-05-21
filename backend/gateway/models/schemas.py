from pydantic import BaseModel # basemodel is classname and pydantic is package and it is used like form validation and it does only work in fastapi

class SigninSchema(BaseModel):#basemodel is the parent class and SigninSchema is the child class which is inherited from BaseModel class. The SigninSchema class is used to validate the data received from the client when the client is trying to sign in. The data received from the client will be in JSON format and it will be converted to an instance of SigninSchema class using Pydantic's model parsing feature. The model_dump() method is used to convert the instance of SigninSchema class back to JSON format before sending it to the Spring Boot application.
#inheritance is used to create a new class which is called SigninSchema and it is inherited from BaseModel class which is defined in pydantic package. The SigninSchema class is used to validate the data received from the client when the client is trying to sign in. The data received from the client will be in JSON format and it will be converted to an instance of SigninSchema class using Pydantic's model parsing feature. The model_dump() method is used to convert the instance of SigninSchema class back to JSON format before sending it to the Spring Boot application.
    username: str
    password: str
class SignupSchema(BaseModel): # the classname should start with capital letter
    email: str
    password: str
    fullname:str
    phone:str