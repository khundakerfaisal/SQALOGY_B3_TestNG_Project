package UtilityFolder;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class utilityPages {

    public static void saveEmployeeInfo(String userName,String Password) throws IOException, ParseException {
        String filePath="./src/test/resources/employee.json";
        JSONParser parser=new JSONParser();
        JSONArray lastAddedArray= (JSONArray) parser.parse(new FileReader(filePath));
        JSONObject lastObject=new JSONObject();
        lastObject.put("UserName",userName);
        lastObject.put("Password",Password);

        lastAddedArray.add(lastObject);

        FileWriter writer=new FileWriter(filePath);
        writer.write(lastAddedArray.toJSONString());
        writer.flush();
        writer.close();

    }

    public static JSONObject getEmployee() throws IOException, ParseException {
        String filePath="./src/test/resources/employee.json";
        JSONParser parser=new JSONParser();
        JSONArray lastAddedArray= (JSONArray) parser.parse(new FileReader(filePath));
        JSONObject lastSaveEmp= (JSONObject) lastAddedArray.get(lastAddedArray.size()-1);
        return lastSaveEmp;
    }
}
