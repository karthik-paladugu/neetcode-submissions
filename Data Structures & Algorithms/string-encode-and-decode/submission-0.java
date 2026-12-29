class Solution {

    public String encode(List<String> strs) {

    StringBuilder encodedString = new StringBuilder();
    String spclChar = "%";
        for(String str :  strs) {
            String eachStrLngth = String.valueOf(str.length());
            encodedString.append(eachStrLngth).append(spclChar).append(str);
        }
        return encodedString.toString();

    }

    public List<String> decode(String str) {
        List<String> decodedString = new ArrayList<>();
        char spclChar = '%';
        
        int i = 0;

        while(i < str.length()) {
            int j = i;
            while(str.charAt(j) != spclChar) {
              j++;
            }
            int length = Integer.parseInt(str.substring(i, j));
            i = j + 1;
            j = i + length;
            decodedString.add(str.substring(i, j));
            i = j;
        }

        return decodedString;


    }
}
