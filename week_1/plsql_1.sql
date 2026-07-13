-- ==========================================
-- CREATE TABLES
-- ==========================================

CREATE TABLE Customers (
    CustomerID NUMBER PRIMARY KEY,
    Name VARCHAR2(50),
    Age NUMBER,
    Balance NUMBER,
    IsVIP VARCHAR2(5)
);

CREATE TABLE Loans (
    LoanID NUMBER PRIMARY KEY,
    CustomerID NUMBER,
    InterestRate NUMBER,
    DueDate DATE,
    FOREIGN KEY (CustomerID) REFERENCES Customers(CustomerID)
);

-- ==========================================
-- INSERT SAMPLE DATA
-- ==========================================

INSERT INTO Customers VALUES (101,'Rahul',65,15000,'FALSE');
INSERT INTO Customers VALUES (102,'Priya',45,8000,'FALSE');
INSERT INTO Customers VALUES (103,'Amit',70,20000,'FALSE');
INSERT INTO Customers VALUES (104,'Sneha',30,5000,'FALSE');
INSERT INTO Customers VALUES (105,'Kiran',62,12000,'FALSE');

INSERT INTO Loans VALUES (201,101,10,TRUNC(SYSDATE)+15);
INSERT INTO Loans VALUES (202,102,11,TRUNC(SYSDATE)+45);
INSERT INTO Loans VALUES (203,103,9,TRUNC(SYSDATE)+20);
INSERT INTO Loans VALUES (204,104,12,TRUNC(SYSDATE)+5);
INSERT INTO Loans VALUES (205,105,10,TRUNC(SYSDATE)+60);

COMMIT;

-- ==========================================
-- SCENARIO 1
-- Apply 1% Discount to Loan Interest Rate
-- for Customers Above 60 Years
-- ==========================================

BEGIN
    FOR c IN (
        SELECT CustomerID
        FROM Customers
        WHERE Age > 60
    )
    LOOP
        UPDATE Loans
        SET InterestRate = InterestRate - 1
        WHERE CustomerID = c.CustomerID;
    END LOOP;

    COMMIT;

    DBMS_OUTPUT.PUT_LINE('Interest rates updated successfully.');
END;
/

-- ==========================================
-- SCENARIO 2
-- Promote Customers to VIP
-- Balance > 10000
-- ==========================================

BEGIN
    FOR c IN (
        SELECT CustomerID
        FROM Customers
        WHERE Balance > 10000
    )
    LOOP
        UPDATE Customers
        SET IsVIP = 'TRUE'
        WHERE CustomerID = c.CustomerID;
    END LOOP;

    COMMIT;

    DBMS_OUTPUT.PUT_LINE('VIP status updated successfully.');
END;
/

-- ==========================================
-- SCENARIO 3
-- Print Reminder for Loans Due Within 30 Days
-- ==========================================

SET SERVEROUTPUT ON;

BEGIN
    FOR l IN (
        SELECT c.Name,
               l.LoanID,
               l.DueDate
        FROM Customers c
        JOIN Loans l
        ON c.CustomerID = l.CustomerID
        WHERE l.DueDate BETWEEN SYSDATE AND SYSDATE + 30
    )
    LOOP
        DBMS_OUTPUT.PUT_LINE(
            'Reminder: Loan ID '
            || l.LoanID
            || ' for '
            || l.Name
            || ' is due on '
            || TO_CHAR(l.DueDate,'DD-MON-YYYY')
        );
    END LOOP;
END;
/

-- ==========================================
-- VERIFY RESULTS
-- ==========================================

SELECT * FROM Customers;

SELECT * FROM Loans;