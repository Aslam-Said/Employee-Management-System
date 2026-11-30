package model.Connection;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import model.EmployeeAndDepartment.Employee;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class ConnectionEmployees {
    private final Path databaseFile;
    private final ObjectMapper mapper;

    public ConnectionEmployees() throws IOException {

        this.mapper = new ObjectMapper()
                .enable(SerializationFeature.INDENT_OUTPUT)
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

        Path folder = Path.of("data");

        this.databaseFile = folder.resolve("employees.json");

        if(Files.notExists(databaseFile)){
            write(new ArrayList<>());
        }

    }

    public ArrayList<Employee> read() throws IOException {
        if (Files.notExists(databaseFile) || Files.size(databaseFile) == 0) {
            return new ArrayList<Employee>();
        }
        return mapper.readValue(databaseFile.toFile(), new TypeReference<ArrayList<Employee>>() {});
    }

    public void write(ArrayList<Employee> employees) throws IOException {
        mapper.writerFor(new TypeReference<ArrayList<Employee>>() {})
                .writeValue(databaseFile.toFile(), employees);
    }

}