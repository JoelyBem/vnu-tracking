<template>
  <div class="container mx-auto p-4">
    <h1 class="text-2xl font-bold mb-4">Nouvelle Demande</h1>
    <div class="space-y-4">
      <div class="flex space-x-4">
        <input type="date" placeholder="Date Début" class="border p-2 rounded w-1/3">
        <input type="date" placeholder="Date Fin" class="border p-2 rounded w-1/3">
        <input type="checkbox" id="half-day" class="mt-2">
        <label for="half-day" class="text-gray-500 ml-1">Demi-journée</label>
      </div>
      <select class="border p-2 rounded w-full">
        <option>Type de Congé</option>
        <option>Congé annuel</option>
        <option>Congé maladie</option>
      </select>
      <textarea placeholder="Motifs" class="border p-2 rounded w-full h-32"></textarea>
      <input type="file" placeholder="Joindre un justificatif" class="border p-2 rounded w-full">
      <div class="flex justify-between mt-4">
        <button class="bg-red-500 text-white px-4 py-2 rounded">Annuler</button>
        <button class="bg-teal-500 text-white px-4 py-2 rounded">Envoyer</button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'LeaveRequest'
}
</script>

<style scoped>
/* Ajoute des styles personnalisés si nécessaire */
</style>