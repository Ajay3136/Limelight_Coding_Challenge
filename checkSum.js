// checkSum
function checkSum(arr, s) {
    // Sort the array first
    arr.sort((a, b) => a - b);

    let i = 0;
    let j = arr.length - 1;

    while (i < j) {
        const sum = arr[i] + arr[j];

        if (sum === s) {
            return true;
        } else if (sum < s) {
            i++;
        } else { // sum > s
            j--;
        }
    }

    return false;
}

// Helper function to run tests
function testFunc(arr, s) {
    console.log("Input array:", arr);
    console.log("Target sum:", s);
    console.log("Result:", checkSum(arr, s));
    console.log("----------");
}

// Test cases
testFunc([1, 3, 2, 6, 8, 11, 4], 35); // false
testFunc([5, 3, 9, 6, 8, 10, 4], 14); // true (10+4)
testFunc([5, 3, 5, 5], 10); // true (5+5)
testFunc([1, 2], 3); // true (1+2)
testFunc([1], 2); // false
