""" print 
        ****
        ****
        ****
        **** 
"""
def p1(n):
    for i in range(0,n):
        for j in range(0,n):
            print("* ",end="")
        print()
""" print 
        *
        **
        ***
        **** 
"""
def p2(n):
    for i in range(0,n+1):
        for j in range(0,i):
            print("* ",end="")
        print()
        
""" print 
        1
        22
        333
        4444    
"""
def p3(n):
    for i in range(0,n+1):
        for j in range(0,i):
            print(i,end="")
        print()
            
""" print
1
12
123
1234
12345    
"""
def p4(n):
    for i in range(1,n+1):
        for j in range(1,i+1):
            print(j,end="")
        print()         
            
          
p4(5)