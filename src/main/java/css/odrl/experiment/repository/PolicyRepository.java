// package css.odrl.experiment.repository;

// import css.odrl.experiment.model.Constraint;
// import css.odrl.experiment.model.Obligation;
// import css.odrl.experiment.model.Permission;
// import css.odrl.experiment.model.Policy;
// import org.springframework.stereotype.Service;

// @Service
// public class PolicyRepository {

//     public Policy getPolicyForResource(String resource) {

//         if ("dataset1".equals(resource)) {

//             Constraint constraint = new Constraint();
//             constraint.setType("role");
//             constraint.setValue("student");

//             Obligation obligation = new Obligation();
//             obligation.setType("anonymize");

//             Permission permission = new Permission();
//             permission.setTarget("dataset1");
//             permission.setAction("read");
//             permission.setAssignee("student");
//             permission.setConstraint(constraint);
//             permission.setObligation(obligation);

//             Policy policy = new Policy();
//             policy.setPermission(permission);

//             return policy;
//         }

//         return null;
//     }
// }
