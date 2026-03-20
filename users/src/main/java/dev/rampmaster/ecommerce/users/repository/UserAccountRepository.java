package dev.rampmaster.ecommerce.users.repository;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import dev.rampmaster.ecommerce.users.model.UserAccount;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;

@Repository
public class UserAccountRepository {

    private static final String COLLECTION = "users";

    private CollectionReference getCollection() {
        return FirestoreClient.getFirestore().collection(COLLECTION);
    }

    public UserAccount save(UserAccount entity) throws ExecutionException, InterruptedException {
        if (entity.getId() == null || entity.getId().isEmpty()) {
            DocumentReference docRef = getCollection().document();
            entity.setId(docRef.getId());
            docRef.set(entity).get();
        } else {
            getCollection().document(entity.getId()).set(entity).get();
        }
        return entity;
    }

    public List<UserAccount> findAll() throws ExecutionException, InterruptedException {
        ApiFuture<QuerySnapshot> future = getCollection().get();
        List<UserAccount> users = new ArrayList<>();
        for (QueryDocumentSnapshot doc : future.get().getDocuments()) {
            users.add(doc.toObject(UserAccount.class));
        }
        return users;
    }

    public Optional<UserAccount> findById(String id) throws ExecutionException, InterruptedException {
        DocumentSnapshot doc = getCollection().document(id).get().get();
        if (doc.exists()) {
            return Optional.ofNullable(doc.toObject(UserAccount.class));
        }
        return Optional.empty();
    }

    public boolean existsById(String id) throws ExecutionException, InterruptedException {
        return getCollection().document(id).get().get().exists();
    }

    public void deleteById(String id) throws ExecutionException, InterruptedException {
        getCollection().document(id).delete().get();
    }

    public Optional<UserAccount> findByEmail(String email) throws ExecutionException, InterruptedException {
        QuerySnapshot snapshot = getCollection()
                .whereEqualTo("email", email).get().get();
        if (!snapshot.isEmpty()) {
            return Optional.ofNullable(
                snapshot.getDocuments().get(0).toObject(UserAccount.class));
        }
        return Optional.empty();
    }
}