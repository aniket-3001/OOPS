serialVersionUID demonstration (run ./demo.sh): serialize with version 1 of the class, change the class (add a field),
then deserialize with version 2. Without an explicit serialVersionUID the JVM computes one from the class shape,
so the ids differ and InvalidClassException is thrown. With the same explicit id the read succeeds and the new field
gets its default value.
