    package entities;


    import java.util.Comparator;
    import java.util.Objects;

    public class Employee implements Comparable<Employee>, Comparator<Employee> {
        private int id;
        private String firstName;
        private String lastName;

        public Employee() {
        }

        public Employee(int id, String firstName, String lastName) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public double calculateSalary() {
            return 0.0;
        }

        @Override
        public int compareTo(Employee o) {
            return Integer.compare(this.id, o.id);
        }

        @Override
        public int compare(Employee o1, Employee o2) {
            int firstCompare = o1.getFirstName().compareTo(o2.getFirstName());
            if (firstCompare != 0) {
                return firstCompare;
            }
            return o1.getLastName().compareTo(o2.getLastName());
        }
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Employee other = (Employee) obj;
            return id == other.id &&
                    Objects.equals(firstName, other.firstName) &&
                    Objects.equals(lastName, other.lastName);
        }
        @Override
        public int hashCode() {
            return Objects.hash(id, firstName, lastName);
        }

        @Override
        public String toString() {
            return id + " - " + firstName + " " + lastName + " (Salary: " + calculateSalary() + ")";
        }

        public static Comparator<Employee> compareByFirstName =
                    Comparator.comparing(Employee::getFirstName);

        public static Comparator<Employee> compareByLastName =
                    Comparator.comparing(Employee::getLastName);

        public static Comparator<Employee> compareByFirstAndLastName =
                    Comparator.comparing(Employee::getFirstName)
                            .thenComparing(Employee::getLastName);

    }
