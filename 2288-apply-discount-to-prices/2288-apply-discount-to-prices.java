class Solution {

    private boolean isPrice(String s){

        for (int i = 1; i < s.length(); i++){
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }

    

    public String discountPrices(String sentence, int discount) {
        
        double ratio = discount/100.0;
        String [] tokens = sentence.split(" ");

        StringBuilder sb = new StringBuilder();

        for (String token : tokens){

            if ( token.charAt(0) != '$' || (!isPrice(token)) || token.length() == 1) {
                sb.append(token);
                sb.append(" ");
                continue;
            }

            long actualPrice = Long.parseLong(token.substring(1));
            double finalPrice = actualPrice*1.0 - actualPrice*ratio ;
            String price = "$" + String.format("%.2f", finalPrice);

            sb.append(price);
            sb.append(" ");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }
}