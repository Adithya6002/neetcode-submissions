class Solution {
public:
    bool isValid(string s) {
    unordered_map<char, char> mp = {
        {')', '('},
        {'}', '{'},
        {']', '['}
    };

    stack<char> st;

    for (char c : s) {

        // Opening bracket
        if (c == '(' || c == '{' || c == '[') {
            st.push(c);
        }

        // Closing bracket
        else {
            // No opening bracket to match
            if (st.empty()) {
                return false;
            }

            // Top doesn't match current closing bracket
            if (st.top() != mp[c]) {
                return false;
            }

            st.pop();
        }
    }

    return st.empty();
}
};
