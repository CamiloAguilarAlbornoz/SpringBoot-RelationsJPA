package com.camilo.curso.springboot.jpa.relationship;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.camilo.curso.springboot.jpa.relationship.entities.Address;
import com.camilo.curso.springboot.jpa.relationship.entities.Client;
import com.camilo.curso.springboot.jpa.relationship.entities.ClientDetails;
import com.camilo.curso.springboot.jpa.relationship.entities.Course;
import com.camilo.curso.springboot.jpa.relationship.entities.Invoice;
import com.camilo.curso.springboot.jpa.relationship.entities.Student;
import com.camilo.curso.springboot.jpa.relationship.repositories.AddressRepository;
import com.camilo.curso.springboot.jpa.relationship.repositories.ClientDetailsRepository;
import com.camilo.curso.springboot.jpa.relationship.repositories.ClientRepository;
import com.camilo.curso.springboot.jpa.relationship.repositories.CourseRepository;
import com.camilo.curso.springboot.jpa.relationship.repositories.InvoiceRepository;
import com.camilo.curso.springboot.jpa.relationship.repositories.StudentRepository;

@SpringBootApplication
public class Application implements CommandLineRunner {

	@Autowired
	private ClientRepository clientRepository;
	
	@Autowired
	private InvoiceRepository invoiceRepository;
	
	@Autowired
	private AddressRepository addressRepository;
	
	@Autowired
	private ClientDetailsRepository clientDetailsRepository;
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private CourseRepository courseRepository;
	
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		/*manyToOne();
		manyToOneFindClintById();
		oneToMany();
		oneToManyFindClientById();
		removeAddress();
		oneToManyFindClientById();
		removeAddress();
		oneToManyBidirectional();
		oneToManyBidirectionalFindById();
		removeOneToMayBidirectional();
		oneToOne();
		oneToOneFindById();
		oneToOneBidirectional();
		oneToOneBidirectionalFindById();
		manyToMany();
		manyToManyById();
		manyToManyByIdStudentCourse();
		removeManyToMany();*/
		manyToManyBidirectional();
		manyToManyByIdBidirectional();
//		removeManyToManyBidirectional();
	}
	
	private void manyToManyByIdBidirectional() {
		Optional<Student> optionalFirstStudent = studentRepository.findById(1);
		optionalFirstStudent.ifPresentOrElse(
			firstStudent -> manyToManyByIdBidirectional(firstStudent),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe el estudiante filtrado");
				}
			}
		);
	}

	private void manyToManyByIdBidirectional(Student firstStudent) {
		Optional<Student> optionalSecondStudent = studentRepository.findById(3);
		optionalSecondStudent.ifPresentOrElse(
			secondStudent -> manyToManyByIdBidirectional(firstStudent, secondStudent),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe el estudiante filtrado");
				}
			}
		);
	}

	@Transactional
	private void manyToManyByIdBidirectional(Student firstStudent, Student secondStudent) {
		Course firstCourse = new Course("Angular de 0 a experto", "Fernando Herrera");
		Course secondCourse = new Course("Angular Pro", "Fernando Herrera");
		firstStudent.setCoursesList(Set.of(firstCourse, secondCourse));
		firstCourse.addStudent(firstStudent);
		secondCourse.addStudent(firstStudent);
		secondStudent.setCoursesList(Set.of(secondCourse));
		secondCourse.addStudent(secondStudent);
		studentRepository.saveAll(Set.of(firstStudent, secondStudent));
	}

	@Transactional
	public void manyToManyBidirectional() {
		Student firstStudent = new Student("Camilo", "Aguilar");
		Student secondStudent = new Student("Mayerly", "Rivera");
		Course firstCourse = new Course("Spring de 0 a experto", "Andrés Guzman");
		Course secondCourse = new Course("Especialización Ciencias Naturales", "UPTC");
		firstStudent.setCoursesList(Set.of(firstCourse, secondCourse));
		firstCourse.addStudent(firstStudent);
		secondCourse.addStudent(firstStudent);
		secondStudent.setCoursesList(Set.of(secondCourse));
		secondCourse.addStudent(secondStudent);
		studentRepository.saveAll(Set.of(firstStudent, secondStudent));
	}
	
	public void removeManyToManyBidirectional() {
		Optional<Student> optionalStudent = studentRepository.findOneWithCourses(4);
		optionalStudent.ifPresentOrElse(
			student -> removeManyToManyBidirectional(student),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("El estudiante filtrado no existe");
				}
			}
		);
	}
	
	public void removeManyToMany() {
		Optional<Student> optionalStudent = studentRepository.findOneWithCourses(1);
		optionalStudent.ifPresentOrElse(
			student -> removeManyToMany(student),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("El estudiante filtrado no existe");
				}
			}
		);
	}
	
	@Transactional
	private void removeManyToManyBidirectional(Student student) {
		Optional<Course> optionalCourse = courseRepository.findOneWithStudents(3);
		Course course = optionalCourse.orElseThrow();
		student.removeCourse(course);
		course.removeStudent(student);
		studentRepository.save(student);
	}

	@Transactional
	private void removeManyToMany(Student student) {
		Optional<Course> optionalCourse = courseRepository.findById(6);
		Course course = optionalCourse.orElseThrow();
		student.removeCourse(course);
		studentRepository.save(student);
	}

	public void manyToManyByIdStudentCourse() {
		Optional<Student> optionalFirstStudent = studentRepository.findOneWithCourses(1);
		optionalFirstStudent.ifPresentOrElse(
			firstStudent -> manyToManyByIdStudentCourse(firstStudent),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe el estudiante filtrado");
				}
			}
		);
	}

	private void manyToManyByIdStudentCourse(Student firstStudent) {
		Optional<Course> optionalFirstCourse = courseRepository.findById(1);
		optionalFirstCourse.ifPresentOrElse(
			firstCourse -> manyToManyByIdStudentCourse(firstStudent, firstCourse),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe el curso filtrado");
				}
			}
		);
	}

	private void manyToManyByIdStudentCourse(Student firstStudent, Course firstCourse) {
		Optional<Course> optionalSecondCourse = courseRepository.findById(2);
		optionalSecondCourse.ifPresentOrElse(
			secondCourse -> manyToManyByIdStudentCourse(firstStudent, firstCourse, secondCourse),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe el curso filtrado");
				}
			}
		);
	}

	@Transactional
	private void manyToManyByIdStudentCourse(Student firstStudent, Course firstCourse, Course secondCourse) {
		firstStudent.addCourse(firstCourse).addCourse(secondCourse);
		studentRepository.save(firstStudent);
	}

	public void manyToManyById() {
		Optional<Student> optionalFirstStudent = studentRepository.findById(1);
		optionalFirstStudent.ifPresentOrElse(
			firstStudent -> manyToManyById(firstStudent),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe el estudiante filtrado");
				}
			}
		);
	}
	
	private void manyToManyById(Student firstStudent) {
		Optional<Student> optionalSecondStudent = studentRepository.findById(2);
		optionalSecondStudent.ifPresentOrElse(
			secondStudent -> manyToManyById(firstStudent, secondStudent),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe el estudiante filtrado");
				}
			}
		);
	}

	@Transactional
	private void manyToManyById(Student firstStudent, Student secondStudent) {
		Course firstCourse = new Course("Angular de 0 a experto", "Fernando Herrera");
		Course secondCourse = new Course("Licenciatura en Ciencias Naturales", "UPTC");
		firstStudent.setCoursesList(Set.of(firstCourse, secondCourse));
		secondStudent.setCoursesList(Set.of(secondCourse));
		studentRepository.saveAll(Set.of(firstStudent, secondStudent));
	}

	@Transactional
	public void manyToMany() {
		Student firstStudent = new Student("Camilo", "Aguilar");
		Student secondStudent = new Student("Mayerly", "Rivera");
		Course firstCourse = new Course("Spring de 0 a experto", "Andrés Guzman");
		Course secondCourse = new Course("Especialización Ciencias Naturales", "UPTC");
		firstStudent.setCoursesList(Set.of(firstCourse, secondCourse));
		secondStudent.setCoursesList(Set.of(secondCourse));
		studentRepository.saveAll(Set.of(firstStudent, secondStudent));
	}
	
	@Transactional
	public void oneToOneBidirectionalFindById() {
		Optional<Client> optionalClient = clientRepository.findById(1);
		optionalClient.ifPresentOrElse(
			client -> {
				ClientDetails clientDetails = new ClientDetails(true, 7654);
				client.setClientDetails(clientDetails);
				clientDetails.setClient(client);
				clientRepository.save(client);
			},
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe el cliente filtrado");
				}
			}
		);
	}
	
	@Transactional
	public void oneToOneBidirectional() {
		Client client = new Client("Mayerly", "Avila");
		ClientDetails clientDetails = new ClientDetails(true, 6543);
		client.setClientDetails(clientDetails);
		clientDetails.setClient(client);
		clientRepository.save(client);
	}
	
	@Transactional
	public void oneToOneFindById() {
		ClientDetails clientDetails = new ClientDetails(true, 5560);
		clientDetailsRepository.save(clientDetails);
		Optional<Client> optionalClient = clientRepository.findById(1);
		optionalClient.ifPresentOrElse(
			client -> {
				client.setClientDetails(clientDetails);
				clientRepository.save(client);
			},
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe el cliente filtrado");
				}
			}
		);
	}
	
	@Transactional
	public void oneToOne() {
		ClientDetails clientDetails = new ClientDetails(true, 5000);
		clientDetailsRepository.save(clientDetails);
		Client client = new Client("Camilo", "Albornoz");
		client.setClientDetails(clientDetails);
		clientRepository.save(client);
	}
	
	public void removeOneToMayBidirectional() {
		Optional<Client> optionalClient = clientRepository.findOne(1);
		optionalClient.ifPresentOrElse(
			client -> removeOneToMayBidirectional(client),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe el cliente filtrado");
				}
			}
		);
	}
	
	public void oneToManyBidirectionalFindById() {
		Optional<Client> optionalClient = clientRepository.findOne(1);
		optionalClient.ifPresentOrElse(
			client -> oneToManyBidirectionalFindById(client),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe el cliente filtrado");
				}
			}
		);
	}
	
	@Transactional
	private void oneToManyBidirectionalFindById(Client client) {
		Invoice invoiceOne = new Invoice("Compras del gym", 100000);
		Invoice invoiceTwo = new Invoice("Compras del concierto", 50000);
		client.safeClient(invoiceOne).safeClient(invoiceTwo);
		clientRepository.save(client);
		System.out.println(client);
	}
	

	private void removeOneToMayBidirectional(Client client) {
		Optional<Invoice> optionalInvoice = invoiceRepository.findById(1);
		optionalInvoice.ifPresentOrElse(
			invoice -> removeOneToMayBidirectional(client, invoice),
			new Runnable() {
				
				@Override
				public void run() {
					System.err.println("No existe la factura filtrada");
				}
			}
		);
	}
	
	@Transactional
	private void removeOneToMayBidirectional(Client client, Invoice invoice) {
		client.removeInvoice(invoice);
		invoice.setClient(null);
		clientRepository.save(client);
		System.out.println(client);
	}

	@Transactional
	public void oneToManyBidirectional() {
		Client client = new Client("Andrés", "Albornoz");
		Invoice invoiceOne = new Invoice("Compras de la casa", 70000);
		Invoice invoiceTwo = new Invoice("Compras de oficina", 80000);
		client.safeClient(invoiceOne).safeClient(invoiceTwo);
		clientRepository.save(client);
		System.out.println(client);
	}
	
	public void removeAddress() {
		Optional<Client> optionalClient = clientRepository.findOneWithAddresses(2);
		optionalClient.ifPresentOrElse(
				client -> removeAddress(client),
				new Runnable() {
					
					@Override
					public void run() {
						System.err.println("No existe el cliente filtrado");
					}
				}
			);
	}
	
	@Transactional
	private void removeAddress(Client client) {
		Optional<Address> optionalAddress = addressRepository.findById(1);
		optionalAddress.ifPresentOrElse(
				address -> {
					client.removeAddress(address);
					clientRepository.save(client);
				},
				new Runnable() {
					
					@Override
					public void run() {
						System.err.println("No existe la dirección filtrada");
					}
				}
			);
	}

	public void oneToManyFindClientById() {
		Optional<Client> optionalClient = clientRepository.findById(2);
		optionalClient.ifPresentOrElse(
				client -> oneToManyFindClientById(client),
				new Runnable() {
					
					@Override
					public void run() {
						System.err.println("No existe el cliente filtrado");
					}
				}
			);
	}
	
	@Transactional
	private void oneToManyFindClientById(Client client) {
		Address addressOne = new Address("Calle 39B #", 6);
		Address addressTwo = new Address("Calle 39B #", 50);
		Set<Address> addressesList = new HashSet<>();
		addressesList.add(addressOne);
		addressesList.add(addressTwo);
		client.setAddressList(addressesList);
		clientRepository.save(client);
		System.out.println(client);
	}
	
	@Transactional
	public void oneToMany() {
		Client client = new Client("Andrés", "Aguilar");
		Address addressOne = new Address("Calle 39B #", 6);
		Address addressTwo = new Address("Calle 39B #", 50);
		client.safeAddress(addressOne);
		client.safeAddress(addressTwo);
		clientRepository.save(client);
		System.out.println(client);
	}
	
	/*
	 * Crea un cliente y una factura y los asocia
	 */
	@Transactional
	public void manyToOne() {
		Client client = new Client("Camilo", "Albornoz");
		clientRepository.save(client);
		
		Invoice invoice = new Invoice("Compras de oficina", 2000);
		invoice.setClient(client);
		Invoice invoiceDB = invoiceRepository.save(invoice);
		System.out.println(invoiceDB);
	}
	
	/*
	 * Crea una factura y la asocia a un
	 * cliente ya existente
	 */
	@Transactional
	public void manyToOneFindClintById() {
		Optional<Client> optionalClient = clientRepository.findById(1);
		optionalClient.ifPresentOrElse(
				 client -> {
					Invoice invoice = new Invoice("Compras de oficina", 2000);
					invoice.setClient(client);
					Invoice invoiceDB = invoiceRepository.save(invoice);
					System.out.println(invoiceDB);
				 }, 
				 new Runnable() {
					
					@Override
					public void run() {
						System.err.println("No existe ese cliente");
					}
				}
		 );
	}
}
