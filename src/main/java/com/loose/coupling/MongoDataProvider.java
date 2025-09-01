package com.loose.coupling;

public class MongoDataProvider implements UserDataProvider{

    @Override
    public String getUserDetails(){
        return "hello i am mongoDB provider ";
    }
}
