package edu.unisabana.tyvs.domain.service;

import edu.unisabana.tyvs.domain.model.*;
import org.junit.Assert;
import org.junit.Test;

public class RegistryTest {

    @Test
    public void shouldReturnInvalidWhenPersonIsNull() {
        // Arrange
        Registry registry = new Registry();

        // Act
        RegisterResult result = registry.registerVoter(null);

        // Assert
        Assert.assertEquals(RegisterResult.INVALID, result);
    }

    @Test
    public void shouldRejectDeadPerson() {
        // Arrange
        Registry registry = new Registry();
        Person p = new Person("Carlos", 10, 40, Gender.MALE, false);

        // Act
        RegisterResult result = registry.registerVoter(p);

        // Assert
        Assert.assertEquals(RegisterResult.DEAD, result);
    }

    @Test
    public void shouldRejectWhenIdIsZeroOrNegative() {
        // Arrange
        Registry registry = new Registry();
        Person p = new Person("Ana", 0, 25, Gender.FEMALE, true);

        // Act
        RegisterResult result = registry.registerVoter(p);

        // Assert
        Assert.assertEquals(RegisterResult.INVALID, result);
    }

    @Test
    public void shouldRejectUnderageAt17() {
        // Arrange
        Registry registry = new Registry();
        Person p = new Person("Juan", 2, 17, Gender.MALE, true);

        // Act
        RegisterResult result = registry.registerVoter(p);

        // Assert
        Assert.assertEquals(RegisterResult.UNDERAGE, result);
    }

    @Test
    public void shouldAcceptAdultAt18() {
        // Arrange
        Registry registry = new Registry();
        Person p = new Person("Laura", 3, 18, Gender.FEMALE, true);

        // Act
        RegisterResult result = registry.registerVoter(p);

        // Assert
        Assert.assertEquals(RegisterResult.VALID, result);
    }

    @Test
    public void shouldAcceptMaxAge120() {
        // Arrange
        Registry registry = new Registry();
        Person p = new Person("Miguel", 4, 120, Gender.MALE, true);

        // Act
        RegisterResult result = registry.registerVoter(p);

        // Assert
        Assert.assertEquals(RegisterResult.VALID, result);
    }

    @Test
    public void shouldRejectInvalidAgeOver120() {
        // Arrange
        Registry registry = new Registry();
        Person p = new Person("Clara", 5, 121, Gender.FEMALE, true);

        // Act
        RegisterResult result = registry.registerVoter(p);

        // Assert
        Assert.assertEquals(RegisterResult.INVALID_AGE, result);
    }

    @Test
    public void shouldRejectDuplicatedPerson() {
        // Arrange
        Registry registry = new Registry();
        Person p1 = new Person("Ana", 777, 30, Gender.FEMALE, true);
        Person p2 = new Person("Ana", 777, 30, Gender.FEMALE, true);

        // Act
        registry.registerVoter(p1);
        RegisterResult result = registry.registerVoter(p2);

        // Assert
        Assert.assertEquals(RegisterResult.DUPLICATED, result);
    }
}
