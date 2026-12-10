package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Lab02Test {

    @Test
    void createsBankAccountWithDefaultBalance() {
        BankAccount account = new BankAccount();

        assertEquals(0, account.getBalance());
    }

    @Test
    void createsBankAccountWithInitialBalance() {
        BankAccount account = new BankAccount(100);

        assertEquals(100, account.getBalance());
    }

    @Test
    void depositsIncreaseBalance() {
        BankAccount account = new BankAccount();
        account.deposit(50);

        assertEquals(50, account.getBalance());
    }

    @Test
    void depositPositiveAmountOnly() {
        BankAccount account = new BankAccount();
        account.deposit(-10);

        assertEquals(0, account.getBalance());
    }

    @Test
    void withdrawDecreasesBalance() {
        BankAccount account = new BankAccount(100);
        account.withdraw(30);

        assertEquals(70, account.getBalance());
    }

    @Test
    void withdrawMoreThanBalanceDoesNotChangeBalance() {
        BankAccount account = new BankAccount(50);
        account.withdraw(100);

        assertEquals(50, account.getBalance());
    }

    @Test
    void withdrawNegativeAmountDoesNotChangeBalance() {
        BankAccount account = new BankAccount(100);
        account.withdraw(-20);

        assertEquals(100, account.getBalance());
    }

    @Test
    void createsProjectTaskWithAllFields() {
        ProjectTask task = new ProjectTask("1", "Task 1", TaskStatus.IN_PROGRESS, 5);

        assertEquals("1", task.getId());
        assertEquals("Task 1", task.getTitle());
        assertEquals(TaskStatus.IN_PROGRESS, task.getStatus());
        assertEquals(5, task.getEstimatedHours());
    }

    @Test
    void createsProjectTaskWithDefaultStatus() {
        ProjectTask task = new ProjectTask();

        assertNotNull(task.getStatus());
        assertEquals(TaskStatus.NEW, task.getStatus());
    }

    @Test
    void createsDataSampleWithAllFields() {
        DataSample sample = new DataSample("s1", "Sample 1", SampleStatus.READY, new double[]{1.0, 2.0, 3.0});

        assertEquals("s1", sample.getId());
        assertEquals("Sample 1", sample.getLabel());
        assertEquals(SampleStatus.READY, sample.getStatus());
        assertEquals(3, sample.getFeatures().length);
    }

    @Test
    void createsDataSampleWithDefaultStatus() {
        DataSample sample = new DataSample();

        assertNotNull(sample.getStatus());
        assertEquals(SampleStatus.READY, sample.getStatus());
    }

    @Test
    void modifiesProjectTaskFields() {
        ProjectTask task = new ProjectTask();

        task.setId("2");
        task.setTitle("Updated Task");
        task.setStatus(TaskStatus.DONE);
        task.setEstimatedHours(10);

        assertEquals("2", task.getId());
        assertEquals("Updated Task", task.getTitle());
        assertEquals(TaskStatus.DONE, task.getStatus());
        assertEquals(10, task.getEstimatedHours());
    }

    @Test
    void modifiesDataSampleFields() {
        DataSample sample = new DataSample();

        sample.setId("s2");
        sample.setLabel("Updated Sample");
        sample.setStatus(SampleStatus.PROCESSING);
        sample.setFeatures(new double[]{4.0, 5.0});

        assertEquals("s2", sample.getId());
        assertEquals("Updated Sample", sample.getLabel());
        assertEquals(SampleStatus.PROCESSING, sample.getStatus());
        assertEquals(2, sample.getFeatures().length);
    }
}