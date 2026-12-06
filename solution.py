class Solution:
    def checkXMatrix(self, grid: list[list[int]]) -> bool:
        r = len(grid) - 1
        n = r + 1
        for i in range(math.ceil(n / 2)):
            for j in range(n):
                if i == j or j == r:
                    if grid[i][j] == 0 or grid[r][j] == 0:
                        return False

                else:
                    if grid[i][j] != 0 or grid[r][j] != 0:
                        return False
                
            r -= 1

        return True
