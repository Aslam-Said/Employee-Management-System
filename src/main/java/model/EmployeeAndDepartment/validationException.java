package model.EmployeeAndDepartment;

import java.util.Map;

public class validationException extends RuntimeException {
    Map<String,String>errors;
    public validationException(Map<String,String>errors){
        super("Validation Failed");
        this.errors=errors;
    }
    public Map<String,String> getErrors(){
        return errors;
    }
}
