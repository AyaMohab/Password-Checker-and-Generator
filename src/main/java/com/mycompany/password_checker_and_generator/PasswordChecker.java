
//by Aya Mohab
    public class PasswordChecker 
{
    
    public static String checkPasswordStrength(String password){
        int maxScore = 10;
        String strength = "";
        
        if (password.length() < 8){
            strength = "Very Weak";
            return "Strength: " + strength + " | The length of a strong password must be at least 8";
        }
        if (password.length() > 12){
            return "Too Long! Password length must be between 8 and 12";
        }
        
        int totalPoints = countUppercase(password) + countLowercase(password) + countNumbers(password) + countSymbols(password);
        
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
        int points = 0;
        
        for (int i=0;i<password.length();i++){
            
            char c = password.charAt(i);
            
                    if (c >= 'A' && c <= 'Z'){
                        points += 6;
                    }
        }
        return points;
    }
    
    public static int countLowercase(String password){
        int points = 0;
        
        for (int i=0;i<password.length();i++){
            
            char c = password.charAt(i);
            
                    if (c >= 'a' && c <= 'z'){
                        points += 4;
                    }
        }
        return points;
    }
    
    public static int countNumbers(String password){
        String numbers = "0123456789";
        int points = 0;
        
        for (int i = 0; i < password.length(); i++){
            for (int j = 0; j < numbers.length(); j++){
                char pass = password.charAt(i);
                char number = numbers.charAt(j);
                if (pass == number){
                    points += 8;
                }
            }
        }
        return points;
    }
    
    public static int countSymbols(String password){
        String symbols = "&*^%!#$_.@)(-=+<>?%";
        int points = 0;
        
        for (int i = 0; i < password.length(); i++){
            for (int j = 0; j < symbols.length(); j++){
                char pass = password.charAt(i);
                char symbol = symbols.charAt(j);
                if (pass == symbol){
                    points += 10;
                }
            }
        }
        return points;
    }
}