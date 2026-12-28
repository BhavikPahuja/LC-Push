class Solution:
    
    def minLights(self, lights: list[int]) -> int:
    
        n = len(lights)
        diff = [0] * (n + 1)
    
        for i in range(n):
    
            if lights[i] > 0:
    
                l = max(0, i - lights[i])
                r = min(n - 1, i + lights[i])
                diff[l] += 1
                diff[r + 1] -= 1
    
        area = [0] * n
        curr = 0
    
        for i in range(n):
    
            curr += diff[i]
            area[i] = 1 if curr > 0 else 0
    
        ans = 0
        cnt = 0
    
        for i in range(n):
    
            if area[i] == 0:
    
                cnt += 1
    
            else:
    
                ans += (cnt + 2) // 3
                cnt = 0
    
        ans += (cnt + 2) // 3
    
        return ans