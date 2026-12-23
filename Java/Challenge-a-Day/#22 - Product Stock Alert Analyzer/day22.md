# Day 22: Product Stock Alert Analyzer
## Test Cases

Use these test cases to check your solution. The challenge uses a fixed HashMap, so temporarily replace the starter inventory with the data for each test case. No user input or arrays are needed.

### Test Case 1: Default Inventory

**Inventory:**

| Product | Quantity |
|---|---:|
| Notebook | 12 |
| Pen | 4 |
| Pencil | 0 |
| Folder | 7 |
| Eraser | 2 |

**Expected results:**
- Low-stock products: Pen, Pencil, Eraser
- Number of low-stock products: 3
- Total quantity: 25
- Out-of-stock product: Pencil

### Test Case 2: All Products Have Sufficient Stock

**Inventory:**

| Product | Quantity |
|---|---:|
| Notebook | 10 |
| Pen | 8 |
| Pencil | 6 |

**Expected results:**
- Low-stock products: None
- Number of low-stock products: 0
- Total quantity: 24
- Out-of-stock products: None

### Test Case 3: All Products Are Low in Stock

**Inventory:**

| Product | Quantity |
|---|---:|
| Notebook | 5 |
| Pen | 3 |
| Pencil | 1 |

**Expected results:**
- Low-stock products: Notebook, Pen, Pencil
- Number of low-stock products: 3
- Total quantity: 9
- Out-of-stock products: None

### Test Case 4: Boundary Values

This checks quantities at the low-stock threshold and at zero.

**Inventory:**

| Product | Quantity |
|---|---:|
| Notebook | 6 |
| Pen | 5 |
| Pencil | 0 |
| Eraser | 4 |

**Expected results:**
- Low-stock products: Pen, Pencil, Eraser
- Number of low-stock products: 3
- Total quantity: 15
- Out-of-stock product: Pencil

### Test Case 5: Empty Inventory

**Inventory:** Empty HashMap.

**Expected results:**
- No products to display
- Low-stock products: None
- Number of low-stock products: 0
- Total quantity: 0
- Out-of-stock products: None

### Test Case 6: One Out-of-Stock Product

**Inventory:**

| Product | Quantity |
|---|---:|
| Notebook | 0 |

**Expected results:**
- Low-stock products: Notebook
- Number of low-stock products: 1
- Total quantity: 0
- Out-of-stock product: Notebook

### Test Case 7: Large Quantities

**Inventory:**

| Product | Quantity |
|---|---:|
| Laptop | 1000 |
| Mouse | 500 |
| Keyboard | 250 |

**Expected results:**
- Low-stock products: None
- Number of low-stock products: 0
- Total quantity: 1750
- Out-of-stock products: None

---

**Reminder:** A product is low in stock when its quantity is **5 or less**. A product is out of stock when its quantity is **exactly 0**.
