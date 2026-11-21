function binarySearch(nums: number[], target : number){
    let left : number = 0;
    let right : number = nums.length - 1;

    while(left < right) {
        let mid : number = Math.floor((left + right) / 2);
        if(target < mid) {
            right = mid;
        }
        if (target > mid) {
            left = mid;
        }
        if (target == mid) {
            return nums[mid];
        }
    }
}

function main() {
    let nums : number[] = [1, 2, 3, 4, 5, 6];
    const target : number = 5;
    binarySearch(nums, target)
}
