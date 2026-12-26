class Solution(object):
    def toggleLightBulbs(self, bulbs):
        """
        :type bulbs: List[int]
        :rtype: List[int]
        """

        n = max(bulbs)
        list_bulb = [0] * (n + 1)

        for bulb in bulbs:
            if list_bulb[bulb] == 0:
                list_bulb[bulb] = 1
            else:
                list_bulb[bulb] = 0

        res = []
        for x in range(1, n + 1):
            if list_bulb[x] == 1:
                res.append(x)

        return res