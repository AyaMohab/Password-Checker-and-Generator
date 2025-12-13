
//by Aya Mohab
    public class PasswordChecker 
{
    
    public static String checkPasswordStrength(String password){
        int maxScore = 10;
        String strength = "";
        
        //Constraints
        if (password.length() < 8){
            strength = "Very Weak";
            return "Strength: " + strength + " | The length of a strong password must be at least 8";
        }
        if (password.length() > 12){
            return "Too Long! Password length must be between 8 and 12";
        }
        if (password.length() == countNumbers(password)){
            strength = "Very Weak";
            return "Strength: " + strength + " | Can't have all of the password as numbers";
        }
        if (password.length() == countSymbols(password)){
            strength = "Very Weak";
            return "Strength: " + strength + " | Can't have all of the password as symbols";
        }
        if (password.length() == countUppercase(password)){
            strength = "Very Weak";
            return "Strength: " + strength + " | Can't have all of the password as uppercase letters";
        }
        
        int totalPoints = (countUppercase(password)*6) + (countLowercase(password)*4) + (countNumbers(password)*8) + (countSymbols(password)*10);
        
        //Adding strength points
        if (password.length() > 8){
            totalPoints += (password.length()-8)*5;
        }
        //Deducting strength points
        if (countSymbols(password) == 0){
            totalPoints -= 6;
        }
        if (countNumbers(password) == 0){
            totalPoints -= 4;
        }
        if (countUppercase(password) == 0 || countLowercase(password) == 0){
            totalPoints -= 2;
        }
        
        int score = totalPoints/maxScore;
        
        if (score <= 2){
            strength = "Very Weak";
        }
        if (score > 2 && score <= 4){
            strength = "Weak";
        }
        if (score > 4 && score <= 6){
            strength = "Medium";
        }
        if (score > 6 && score <= 8){
            strength = "Strong";
        }
        if (score > 8 && score <= 10){
            strength = "Very Strong";
        }
        if (score > 10){
            score = 10;
            strength = "Very Strong";
        }
                
        return "Score: " + score + " | Strength: " + strength;
        
}
    public static int countUppercase(String password){
        int count = 0;
        
        for (int i=0;i<password.length();i++){
            
            char c = password.charAt(i);
            
                    if (c >= 'A' && c <= 'Z'){
                        count++;
                    }
        }
        return count;
    }
    
    public static int countLowercase(String password){
        int count = 0;
        
        for (int i=0;i<password.length();i++){
            
            char c = password.charAt(i);
            
                    if (c >= 'a' && c <= 'z'){
                        count++;
                    }
        }
        return count;
    }
    
    public static int countNumbers(String password){
        String numbers = "0123456789";
        int count = 0;
        
        for (int i = 0; i < password.length(); i++){
            for (int j = 0; j < numbers.length(); j++){
                char pass = password.charAt(i);
                char number = numbers.charAt(j);
                if (pass == number){
                    count++;
                }
            }
        }
        return count;
    }
    
    public static int countSymbols(String password){
        String symbols = "&*^%!#$_.@)(-=+<>?%";
        int count = 0;
        
        for (int i = 0; i < password.length(); i++){
            for (int j = 0; j < symbols.length(); j++){
                char pass = password.charAt(i);
                char symbol = symbols.charAt(j);
                if (pass == symbol){
                    count++;
                }
            }
        }
        return count;
    }
}
