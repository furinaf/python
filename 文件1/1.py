def print_diamond(rows):
    # 打印菱形的上半部分
    for i in range(1, rows + 1):
        print(' ' * (rows - i) + '*' * (2 * i - 1))
    
    # 打印菱形的下半部分
    for i in range(rows - 1, 0, -1):
        print(' ' * (rows - i) + '*' * (2 * i - 1))

# 主程序
if __name__ == "__main__":
    m = int(input("请输入要输出的行数: "))
    m = int(input("请输入要输出的行数: "))
    print_diamond(m)