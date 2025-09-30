    package org.spring.finance_traker.Config;

    import org.spring.finance_traker.Model.Category;
    import org.spring.finance_traker.Repository.CategoryRepo;
    import org.springframework.boot.CommandLineRunner;
    import org.springframework.stereotype.Component;

    import java.util.List;

    @Component
    public class DataInitializer implements CommandLineRunner {


        private final CategoryRepo categoryRepo;

        public DataInitializer(CategoryRepo categoryRepo) {
            this.categoryRepo = categoryRepo;
        }

        @Override
        public void run(String... args) throws Exception {

            if (categoryRepo.count() == 0) {
                List<String> defaultCategories = List.of("Food","Travel","Electricity","Rent","Shopping","Grocery","Stationary","Fees","Accessories","Others");

                for(String name: defaultCategories){
                    if(!categoryRepo.existsByName(name)){
                        Category category= new Category();
                        category.setName(name);
                        categoryRepo.save(category);
                    }
                }

            }
        }
    }
