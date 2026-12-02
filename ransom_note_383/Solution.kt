package ransom_note_383

class Solution {

    fun canConstruct(ransomNote: String, magazine: String) : Boolean{

        if (ransomNote.length > magazine.length) {return false}

        var letters = magazine

        for (char in ransomNote){

            if (letters.contains(char.toString())){

                letters = letters.replaceFirst(char.toString(), "")

            } else return false

        }

        return true


    }


}