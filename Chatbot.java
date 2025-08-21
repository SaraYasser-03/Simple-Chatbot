import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Chatbot {
    // final, static -> shared, constant reference for all instances of the class, 
    private static final Map<String, String[]> CATEGORIES = initializeCategoriesMap();
    private static final Map<String, String> RESPONSES = initializeResponsesMap();

    private static Map<String, String []> initializeCategoriesMap(){
        Map<String, String []> map = new HashMap<>();
        map.put("Billing", new String[]{"Overcharges", "Missing Payments"});
        map.put("Network Issues", new String[]{"Slow Connection", "No Connection"});
        return map;
    }

    private static Map<String, String> initializeResponsesMap(){
        Map<String,String> map = new HashMap<>();
        map.put("Billing","You can ask about overcharges or missing payments.");
        map.put("Network Issues","You can ask about Slow Connection or No Connection.");
        map.put("Overcharges","Please provide your account number for investigation.");
        map.put("Missing Payments","Please provide your account number and any details about the payments in question, for investigation.");
        map.put("Slow Connection","Restart your router and try again.");
        map.put("No Connection","Unplug your router and modem from the power source. Wait about 30 seconds, and plug them back in: first the modem, then the router.");
        return map;
    }

    public static String processUserInput(String input) {
                        
        if (input.equalsIgnoreCase("yes"))
            return getCategoriesList();
        if (input.equals("0") || input.equalsIgnoreCase("no")|| input.equalsIgnoreCase("exit") ) {
            return "Thank you for using Orange Customer Service Chatbot";
        }

        //set -> collection of unique, unordered elements(keys)
        Set<String> categories = CATEGORIES.keySet();    
        for (String category : categories) {
            if (input.contains(category.toLowerCase())) {
                return RESPONSES.get(category); 
            }
            for (String subcategory : CATEGORIES.get(category)) {
                if (input.contains(subcategory.toLowerCase())) {
                    return RESPONSES.get(subcategory) + "\n Do You have any other inquiry? (Yes/No)";
                }
            }
        }
        return "I am sorry, I am not sure I understand. Can you rephrase that for me?\n" + getCategoriesList();
    }


    private static String getCategoriesList(){
        return "I can assist you with:\n"+
        "- Billing (Overcharges - Missing Payments) \n"+
        "- Netwrok Issues (Slow Connection - No connection) \n" +
        "- If you want to exit press 0";
    }

}
