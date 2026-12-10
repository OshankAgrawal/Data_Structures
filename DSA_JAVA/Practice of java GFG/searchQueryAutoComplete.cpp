#include <bits/stdc++.h>
using namespace std;

class AutoCompleteSystem {
  public:
    unordered_map<string,int> freqMap;
    string currentQuery;
    
    AutoCompleteSystem(vector<string>& sentences, vector<int>& times) {
        // write code for constructor
        for (int i = 0; i<sentences.size(); i++){
            freqMap[sentences[i]]=times[i];
        }
    }

    vector<string> input(char c) {
        // write code to return the top 3 suggestions when the current character in the
        // stream is c c == '#' means , the current query is complete and you may save
        // the entire query into historical data
        if (c=='#'){
            freqMap[currentQuery]++;
            currentQuery = "";
            return {};
        }
        currentQuery+=c;
        
        vector<pair<string,int>> matches;
        for (auto& entry : freqMap){
            if (entry.first.substr(0, currentQuery.size()) == currentQuery){
                matches.push_back(entry);
            }
        }
        
        sort(matches.begin(), matches.end(), [](const pair<string, int>& a, const pair<string, int>& b){
            if (a.second == b.second) {
                return a.first < b.first;
            }
            return a.second > b.second;
        });
        
        vector<string> result;
        for (int i = 0; i < min(3, (int)matches.size()); i++) {
            result.push_back(matches[i].first);
        }
        
    
        return result;
    }    
};



/**
 * Your AutoCompleteSystem object will be instantiated and called as such:
 * AutoCompleteSystem* obj = new AutoCompleteSystem(sentences, times);
 * vector<string> param_1 = obj->input(c);
 */