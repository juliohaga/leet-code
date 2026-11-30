package majority_element_169

class Solution (){


    fun main(){
        println(majorityElement(intArrayOf(3, 2, 3)))
    }

    fun majorityElement(nums: IntArray): Int {


        for (num in nums) {

            if (nums.count {it == num} >= nums.size/2 + nums.size % 2){

                return num

            }

        }

        return 0


    }

}